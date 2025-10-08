package com.tencent.liteav.videoproducer.capture;

import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.tencent.liteav.audio2.SystemLoopbackRecorder2;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.l;
import com.tencent.rtmp.video.ScreenCaptureService;
import com.tencent.rtmp.video.TXScreenCapture;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes13.dex */
public class VirtualDisplayManager {

    /* renamed from: b */
    private static volatile VirtualDisplayManager f28531b;
    private byte _hellAccFlag_;

    /* renamed from: c */
    private final Context f28533c;

    /* renamed from: g */
    private MediaProjection f28537g;

    /* renamed from: e */
    private final Map<Surface, a> f28535e = new HashMap();

    /* renamed from: f */
    private boolean f28536f = false;

    /* renamed from: h */
    private final Runnable f28538h = f.a(this);

    /* renamed from: i */
    private final MediaProjection.Callback f28539i = new AnonymousClass1();

    /* renamed from: d */
    private final Handler f28534d = new CustomHandler(Looper.getMainLooper());

    /* renamed from: a */
    public final l f28532a = new l();

    /* renamed from: com.tencent.liteav.videoproducer.capture.VirtualDisplayManager$1 */
    public class AnonymousClass1 extends MediaProjection.Callback {
        public AnonymousClass1() {
        }

        @Override // android.media.projection.MediaProjection.Callback
        public final void onStop() {
            LiteavLog.e("VirtualDisplayManager", "MediaProjection session is no longer valid");
            VirtualDisplayManager.this.f28532a.a(j.a(VirtualDisplayManager.this));
        }
    }

    public interface VirtualDisplayListener {
        void onCaptureError();

        void onStartFinish(boolean z16, boolean z17);
    }

    public static class a {

        /* renamed from: a */
        public Surface f28541a;

        /* renamed from: b */
        public int f28542b;

        /* renamed from: c */
        public int f28543c;

        /* renamed from: d */
        public VirtualDisplayListener f28544d;

        /* renamed from: e */
        public VirtualDisplay f28545e;

        private a() {
        }

        public /* synthetic */ a(byte b16) {
            this();
        }
    }

    private VirtualDisplayManager(Context context) {
        this.f28533c = context.getApplicationContext();
    }

    public static VirtualDisplayManager a(Context context) {
        if (f28531b == null) {
            synchronized (VirtualDisplayManager.class) {
                if (f28531b == null) {
                    f28531b = new VirtualDisplayManager(context);
                }
            }
        }
        return f28531b;
    }

    public static /* synthetic */ void c(VirtualDisplayManager virtualDisplayManager) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        HashMap map = new HashMap(virtualDisplayManager.f28535e);
        virtualDisplayManager.f28535e.clear();
        for (a aVar : map.values()) {
            VirtualDisplayListener virtualDisplayListener = aVar.f28544d;
            if (virtualDisplayListener != null) {
                if (aVar.f28545e != null) {
                    virtualDisplayListener.onCaptureError();
                } else {
                    virtualDisplayListener.onStartFinish(false, false);
                }
            }
        }
        virtualDisplayManager.a(false);
    }

    private void b() {
        LiteavLog.i("VirtualDisplayManager", "stopScreenCaptureService");
        try {
            this.f28533c.stopService(new Intent(this.f28533c, (Class<?>) ScreenCaptureService.class));
        } catch (Throwable unused) {
        }
    }

    private static void b(MediaProjection mediaProjection) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Class.forName("com.tencent.liteav.audio.SystemLoopbackRecorder").getMethod("notifyMediaProjectionState", MediaProjection.class).invoke(null, mediaProjection);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e16) {
            LiteavLog.e("VirtualDisplayManager", "fail to send media projection session " + e16.getMessage());
        }
        try {
            int i16 = SystemLoopbackRecorder2.f27779a;
            SystemLoopbackRecorder2.class.getMethod("notifyMediaProjectionState", MediaProjection.class).invoke(null, mediaProjection);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e17) {
            LiteavLog.e("VirtualDisplayManager", "fail to send media projection session " + e17.getMessage());
        }
    }

    private void a() {
        for (a aVar : this.f28535e.values()) {
            if (aVar.f28545e == null) {
                try {
                    aVar.f28545e = this.f28537g.createVirtualDisplay("TXCScreenCapture", aVar.f28542b, aVar.f28543c, 1, 1, aVar.f28541a, null, null);
                    LiteavLog.i("VirtualDisplayManager", "create VirtualDisplay " + aVar.f28545e);
                    VirtualDisplayListener virtualDisplayListener = aVar.f28544d;
                    if (virtualDisplayListener != null) {
                        virtualDisplayListener.onStartFinish(true, false);
                    }
                } catch (Throwable th6) {
                    LiteavLog.e("VirtualDisplayManager", "create VirtualDisplay error ", th6);
                    VirtualDisplayListener virtualDisplayListener2 = aVar.f28544d;
                    if (virtualDisplayListener2 != null) {
                        virtualDisplayListener2.onStartFinish(false, false);
                    }
                }
            }
        }
    }

    public void a(boolean z16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f28535e.isEmpty()) {
            if (z16) {
                this.f28532a.a(this.f28538h, TimeUnit.SECONDS.toMillis(1L));
                return;
            }
            LiteavLog.i("VirtualDisplayManager", "Stop media projection session " + this.f28537g);
            if (this.f28537g != null) {
                b((MediaProjection) null);
                try {
                    this.f28537g.unregisterCallback(this.f28539i);
                    this.f28537g.stop();
                } catch (Throwable th6) {
                    LiteavLog.w("VirtualDisplayManager", "stop media projection session with exception ", th6);
                }
                this.f28537g = null;
            }
            b();
        }
    }

    public final void a(MediaProjection mediaProjection) {
        this.f28532a.a(i.a(this, mediaProjection));
    }

    public static /* synthetic */ void a(VirtualDisplayManager virtualDisplayManager, MediaProjection mediaProjection) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        virtualDisplayManager.f28536f = false;
        if (mediaProjection == null) {
            HashMap map = new HashMap(virtualDisplayManager.f28535e);
            virtualDisplayManager.f28535e.clear();
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                VirtualDisplayListener virtualDisplayListener = ((a) it.next()).f28544d;
                if (virtualDisplayListener != null) {
                    virtualDisplayListener.onStartFinish(false, true);
                }
            }
            virtualDisplayManager.b();
            return;
        }
        LiteavLog.i("VirtualDisplayManager", "Got session ".concat(String.valueOf(mediaProjection)));
        virtualDisplayManager.f28537g = mediaProjection;
        mediaProjection.registerCallback(virtualDisplayManager.f28539i, virtualDisplayManager.f28534d);
        virtualDisplayManager.a();
        b(virtualDisplayManager.f28537g);
        virtualDisplayManager.a(true);
    }

    public static /* synthetic */ void a(VirtualDisplayManager virtualDisplayManager, Surface surface) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        VirtualDisplay virtualDisplay;
        if (surface != null) {
            a aVarRemove = virtualDisplayManager.f28535e.remove(surface);
            if (aVarRemove != null && (virtualDisplay = aVarRemove.f28545e) != null) {
                virtualDisplay.release();
                LiteavLog.i("VirtualDisplayManager", "VirtualDisplay released, " + aVarRemove.f28545e);
            }
            virtualDisplayManager.a(true);
        }
    }

    public static void a(VirtualDisplayManager virtualDisplayManager, Surface surface, int i16, int i17, MediaProjection mediaProjection, VirtualDisplayListener virtualDisplayListener) {
        if (surface == null) {
            LiteavLog.e("VirtualDisplayManager", "surface is null!");
            virtualDisplayListener.onStartFinish(false, false);
            return;
        }
        a aVar = new a((byte) 0);
        aVar.f28541a = surface;
        aVar.f28542b = i16;
        aVar.f28543c = i17;
        aVar.f28544d = virtualDisplayListener;
        aVar.f28545e = null;
        virtualDisplayManager.f28535e.put(surface, aVar);
        l lVar = virtualDisplayManager.f28532a;
        Runnable runnable = virtualDisplayManager.f28538h;
        if (runnable != null) {
            lVar.f27979a.remove(runnable);
            synchronized (lVar) {
                Iterator<l.a> it = lVar.f27981c.iterator();
                while (it.hasNext()) {
                    l.a next = it.next();
                    if (next != null && runnable == next.f27982a) {
                        l.this.f27980b.removeCallbacks(next.f27984c);
                        l.this.f27979a.remove(next.f27983b);
                        it.remove();
                    }
                }
            }
        }
        MediaProjection mediaProjection2 = virtualDisplayManager.f28537g;
        if (mediaProjection2 != null || mediaProjection != null) {
            if (mediaProjection != null && mediaProjection2 != mediaProjection) {
                LiteavLog.i("VirtualDisplayManager", "start capture with media projection from user:".concat(String.valueOf(mediaProjection)));
                virtualDisplayManager.a(mediaProjection);
                return;
            } else {
                virtualDisplayManager.a();
                return;
            }
        }
        if (virtualDisplayManager.f28536f) {
            return;
        }
        virtualDisplayManager.f28536f = true;
        Intent intent = new Intent(virtualDisplayManager.f28533c, (Class<?>) TXScreenCapture.TXScreenCaptureAssistantActivity.class);
        intent.addFlags(268435456);
        Context context = virtualDisplayManager.f28533c;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/liteav/videoproducer/capture/VirtualDisplayManager", "a", "(Lcom/tencent/liteav/videoproducer/capture/VirtualDisplayManager;Landroid/view/Surface;IILandroid/media/projection/MediaProjection;Lcom/tencent/liteav/videoproducer/capture/VirtualDisplayManager$VirtualDisplayListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/liteav/videoproducer/capture/VirtualDisplayManager", "a", "(Lcom/tencent/liteav/videoproducer/capture/VirtualDisplayManager;Landroid/view/Surface;IILandroid/media/projection/MediaProjection;Lcom/tencent/liteav/videoproducer/capture/VirtualDisplayManager$VirtualDisplayListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
