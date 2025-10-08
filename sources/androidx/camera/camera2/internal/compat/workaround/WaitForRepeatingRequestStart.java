package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.Camera2CaptureCallbacks;
import androidx.camera.camera2.internal.SynchronizedCaptureSession;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.Quirks;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m3.k;
import m3.m;
import m3.o;
import m3.p;
import ma.a;

/* loaded from: classes14.dex */
public class WaitForRepeatingRequestStart {
    private final boolean mHasCaptureSessionStuckQuirk;
    private boolean mHasSubmittedRepeating;
    k mStartStreamingCompleter;
    private final a mStartStreamingFuture;
    private final Object mLock = new Object();
    private final CameraCaptureSession.CaptureCallback mCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: androidx.camera.camera2.internal.compat.workaround.WaitForRepeatingRequestStart.1
        public AnonymousClass1() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i16) {
            k kVar = WaitForRepeatingRequestStart.this.mStartStreamingCompleter;
            if (kVar != null) {
                kVar.f302102d = true;
                o oVar = kVar.f302100b;
                if (oVar != null && oVar.f302105e.cancel(true)) {
                    kVar.f302099a = null;
                    kVar.f302100b = null;
                    kVar.f302101c = null;
                }
                WaitForRepeatingRequestStart.this.mStartStreamingCompleter = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j16, long j17) {
            k kVar = WaitForRepeatingRequestStart.this.mStartStreamingCompleter;
            if (kVar != null) {
                kVar.a(null);
                WaitForRepeatingRequestStart.this.mStartStreamingCompleter = null;
            }
        }
    };

    /* renamed from: androidx.camera.camera2.internal.compat.workaround.WaitForRepeatingRequestStart$1 */
    public class AnonymousClass1 extends CameraCaptureSession.CaptureCallback {
        public AnonymousClass1() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i16) {
            k kVar = WaitForRepeatingRequestStart.this.mStartStreamingCompleter;
            if (kVar != null) {
                kVar.f302102d = true;
                o oVar = kVar.f302100b;
                if (oVar != null && oVar.f302105e.cancel(true)) {
                    kVar.f302099a = null;
                    kVar.f302100b = null;
                    kVar.f302101c = null;
                }
                WaitForRepeatingRequestStart.this.mStartStreamingCompleter = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j16, long j17) {
            k kVar = WaitForRepeatingRequestStart.this.mStartStreamingCompleter;
            if (kVar != null) {
                kVar.a(null);
                WaitForRepeatingRequestStart.this.mStartStreamingCompleter = null;
            }
        }
    }

    @FunctionalInterface
    public interface OpenCaptureSession {
        a run(CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat, List<DeferrableSurface> list);
    }

    @FunctionalInterface
    public interface SingleRepeatingRequest {
        int run(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);
    }

    public WaitForRepeatingRequestStart(Quirks quirks) {
        this.mHasCaptureSessionStuckQuirk = quirks.contains(CaptureSessionStuckQuirk.class);
        if (shouldWaitRepeatingSubmit()) {
            this.mStartStreamingFuture = p.a(new m() { // from class: androidx.camera.camera2.internal.compat.workaround.WaitForRepeatingRequestStart$$a
                @Override // m3.m
                public final Object attachCompleter(k kVar) {
                    return this.f5839a.lambda$new$0(kVar);
                }
            });
        } else {
            this.mStartStreamingFuture = Futures.immediateFuture(null);
        }
    }

    public /* synthetic */ Object lambda$new$0(k kVar) {
        this.mStartStreamingCompleter = kVar;
        return "WaitForRepeatingRequestStart[" + this + "]";
    }

    public static /* synthetic */ a lambda$openCaptureSession$1(OpenCaptureSession openCaptureSession, CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat, List list, List list2) {
        return openCaptureSession.run(cameraDevice, sessionConfigurationCompat, list);
    }

    public a getStartStreamFuture() {
        return Futures.nonCancellationPropagating(this.mStartStreamingFuture);
    }

    public void onSessionEnd() {
        synchronized (this.mLock) {
            if (shouldWaitRepeatingSubmit() && !this.mHasSubmittedRepeating) {
                this.mStartStreamingFuture.cancel(true);
            }
        }
    }

    public a openCaptureSession(final CameraDevice cameraDevice, final SessionConfigurationCompat sessionConfigurationCompat, final List<DeferrableSurface> list, List<SynchronizedCaptureSession> list2, final OpenCaptureSession openCaptureSession) {
        ArrayList arrayList = new ArrayList();
        Iterator<SynchronizedCaptureSession> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getOpeningBlocker());
        }
        return FutureChain.from(Futures.successfulAsList(arrayList)).transformAsync(new AsyncFunction() { // from class: androidx.camera.camera2.internal.compat.workaround.WaitForRepeatingRequestStart$$b
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public final a apply(Object obj) {
                return WaitForRepeatingRequestStart.lambda$openCaptureSession$1(openCaptureSession, cameraDevice, sessionConfigurationCompat, list, (List) obj);
            }
        }, CameraXExecutors.directExecutor());
    }

    public int setSingleRepeatingRequest(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback, SingleRepeatingRequest singleRepeatingRequest) {
        int iRun;
        synchronized (this.mLock) {
            if (shouldWaitRepeatingSubmit()) {
                captureCallback = Camera2CaptureCallbacks.createComboCallback(this.mCaptureCallback, captureCallback);
                this.mHasSubmittedRepeating = true;
            }
            iRun = singleRepeatingRequest.run(captureRequest, captureCallback);
        }
        return iRun;
    }

    public boolean shouldWaitRepeatingSubmit() {
        return this.mHasCaptureSessionStuckQuirk;
    }
}
