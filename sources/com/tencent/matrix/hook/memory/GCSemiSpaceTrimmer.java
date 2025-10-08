package com.tencent.matrix.hook.memory;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.cso.CsoLoader;
import eh.d;
import hh.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import vi.j;

/* loaded from: classes11.dex */
public final class GCSemiSpaceTrimmer {

    /* renamed from: h, reason: collision with root package name */
    public static final GCSemiSpaceTrimmer f34069h = new GCSemiSpaceTrimmer();

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f34070i = Pattern.compile("[^0-9]");

    /* renamed from: j, reason: collision with root package name */
    public static final long f34071j = TimeUnit.MINUTES.toMillis(3);

    /* renamed from: a, reason: collision with root package name */
    public d f34072a = null;

    /* renamed from: b, reason: collision with root package name */
    public float f34073b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public long f34074c = f34071j;

    /* renamed from: d, reason: collision with root package name */
    public HandlerThread f34075d = null;

    /* renamed from: e, reason: collision with root package name */
    public Handler f34076e = null;

    /* renamed from: f, reason: collision with root package name */
    public boolean f34077f = false;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f34078g = new a(this);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeInstall();

    private native boolean nativeIsCompatible();

    public final boolean b() {
        synchronized (this) {
            if (this.f34077f) {
                return true;
            }
            try {
                d dVar = this.f34072a;
                if (dVar != null) {
                    dVar.loadLibrary("matrix-hookcommon");
                    this.f34072a.loadLibrary("matrix-memoryhook");
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("matrix-hookcommon");
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/matrix/hook/memory/GCSemiSpaceTrimmer", "ensureNativeLibLoaded", "()Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    CsoLoader.e((String) arrayList.get(0));
                    ie0.a.f(obj, "com/tencent/matrix/hook/memory/GCSemiSpaceTrimmer", "ensureNativeLibLoaded", "()Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("matrix-memoryhook");
                    Object obj2 = new Object();
                    Collections.reverse(arrayList2);
                    ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/matrix/hook/memory/GCSemiSpaceTrimmer", "ensureNativeLibLoaded", "()Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    CsoLoader.e((String) arrayList2.get(0));
                    ie0.a.f(obj2, "com/tencent/matrix/hook/memory/GCSemiSpaceTrimmer", "ensureNativeLibLoaded", "()Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                }
                this.f34077f = true;
            } catch (Throwable th6) {
                j.d("Matrix.GCSemiSpaceTrimmer", th6, "Fail to load native library.", new Object[0]);
                this.f34077f = false;
            }
            return this.f34077f;
        }
    }

    public boolean c(float f16, long j16, Looper looper) {
        synchronized (this) {
            if (!b()) {
                j.b("Matrix.GCSemiSpaceTrimmer", "Fail to load native library.", new Object[0]);
                return false;
            }
            this.f34073b = f16;
            if (j16 > 0) {
                this.f34074c = j16;
            } else {
                if (j16 != 0) {
                    j.b("Matrix.GCSemiSpaceTrimmer", "vmsizeSampleInterval cannot less than zero. (value: " + j16 + ")", new Object[0]);
                    return false;
                }
                this.f34074c = f34071j;
            }
            if (looper != null) {
                this.f34076e = new Handler(looper);
            } else {
                HandlerThread handlerThread = new HandlerThread("Matrix.GCSST");
                this.f34075d = handlerThread;
                handlerThread.start();
                this.f34076e = new Handler(this.f34075d.getLooper());
            }
            this.f34076e.postDelayed(this.f34078g, this.f34074c);
            j.c("Matrix.GCSemiSpaceTrimmer", "Installed, critcal_vmsize_ratio: %s, vmsize_sample_interval: %s", Float.valueOf(f16), Long.valueOf(j16));
            return true;
        }
    }

    public boolean d() {
        synchronized (this) {
            if (!b()) {
                return false;
            }
            return nativeIsCompatible();
        }
    }
}
