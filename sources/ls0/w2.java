package ls0;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.maas.camstudio.MJCaptureSession;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingAndroidCamo;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes13.dex */
public final class w2 implements com.tencent.maas.camstudio.t0, SurfaceTexture.OnFrameAvailableListener {
    public static boolean A;
    public static oh5.o B;
    public static boolean C;
    public static Boolean D;

    /* renamed from: e */
    public static di5.r f300103e;

    /* renamed from: f */
    public static MJCaptureSession f300104f;

    /* renamed from: g */
    public static um0.h f300105g;

    /* renamed from: h */
    public static lm0.c f300106h;

    /* renamed from: i */
    public static SurfaceTexture f300107i;

    /* renamed from: m */
    public static n2 f300108m;

    /* renamed from: n */
    public static EGLSurface f300109n;

    /* renamed from: o */
    public static HandlerThread f300110o;

    /* renamed from: p */
    public static Handler f300111p;

    /* renamed from: q */
    public static Surface f300112q;

    /* renamed from: r */
    public static boolean f300113r;

    /* renamed from: t */
    public static int f300115t;

    /* renamed from: u */
    public static int f300116u;

    /* renamed from: v */
    public static int f300117v;

    /* renamed from: w */
    public static int f300118w;

    /* renamed from: x */
    public static CountDownLatch f300119x;

    /* renamed from: y */
    public static CountDownLatch f300120y;

    /* renamed from: z */
    public static CountDownLatch f300121z;

    /* renamed from: d */
    public static final w2 f300102d = new w2();

    /* renamed from: s */
    public static m2 f300114s = m2.f299813d;
    public static boolean E = true;

    public final MJCaptureSession a() throws InterruptedException {
        if (!d()) {
            return null;
        }
        CountDownLatch countDownLatch = f300120y;
        if (countDownLatch != null) {
            countDownLatch.await();
        }
        return f300104f;
    }

    public final synchronized void b(boolean z16) {
        if (f300111p == null) {
            String str = "maas-Camera" + hashCode();
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a(str, -4);
            handlerThreadA.start();
            Handler handler = new Handler(handlerThreadA.getLooper());
            f300110o = handlerThreadA;
            f300111p = handler;
            if (f300105g == null) {
                f300119x = new CountDownLatch(1);
                EGLContext eGLContextD = null;
                if (!z16) {
                    g5 g5Var = g5.f299614a;
                    if (g5Var.t()) {
                        eGLContextD = g5Var.q().d();
                    }
                }
                Handler handler2 = f300111p;
                if (handler2 != null) {
                    handler2.post(new r2(eGLContextD));
                }
            }
        }
    }

    public final void c(float[] textureTransform, int i16, int i17) {
        int i18;
        lm0.c cVar = f300106h;
        if (cVar != null) {
            int i19 = cVar.f298746e;
            n2 n2Var = f300108m;
            if (n2Var != null) {
                kotlin.jvm.internal.o.g(textureTransform, "textureTransform");
                if (n2Var.f299853c == -1) {
                    n2Var.f299851a = i16;
                    n2Var.f299852b = i17;
                    um0.g gVar = um0.i.f374260a;
                    n2Var.f299853c = gVar.g(i16, i17);
                    int iO = gVar.o();
                    n2Var.f299854d = iO;
                    int i26 = n2Var.f299853c;
                    GLES20.glBindFramebuffer(36160, iO);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, i26, 0);
                }
                if (i17 == n2Var.f299852b && i16 == n2Var.f299851a) {
                    i18 = 0;
                } else {
                    GLES20.glBindTexture(3553, n2Var.f299853c);
                    i18 = 0;
                    GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i16, i17, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
                    n2Var.f299851a = i16;
                    n2Var.f299852b = i17;
                    GLES20.glBindTexture(3553, 0);
                }
                GLES20.glBindFramebuffer(36160, n2Var.f299854d);
                n2Var.b(i19, textureTransform, i16, i17, i16, i17, true);
                GLES20.glBindFramebuffer(36160, i18);
            }
        }
    }

    public final boolean d() {
        StringBuilder sb6 = new StringBuilder("usePreloadCaptureSession ");
        boolean z16 = false;
        sb6.append(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigShootComposingAndroidCamo()) == 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMJCaptureSessionPreload", sb6.toString(), null);
        boolean z17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigShootComposingAndroidCamo()) == 1;
        Boolean bool = D;
        if (bool == null) {
            return z17;
        }
        boolean zB = kotlin.jvm.internal.o.b(bool, Boolean.TRUE);
        if (z17 && zB) {
            z16 = true;
        }
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0090 A[Catch: Exception -> 0x0150, TryCatch #0 {Exception -> 0x0150, blocks: (B:71:0x0007, B:73:0x0019, B:75:0x001f, B:77:0x002c, B:79:0x0030, B:82:0x0067, B:84:0x006d, B:86:0x0090, B:87:0x0093, B:90:0x009a, B:92:0x00a0, B:94:0x00a4, B:97:0x00a9, B:99:0x00b8, B:102:0x00bd, B:104:0x00c1, B:106:0x00c7, B:107:0x00d3, B:113:0x00ee, B:115:0x00f2, B:116:0x010e, B:118:0x0112, B:120:0x0122, B:123:0x012c, B:125:0x0134, B:108:0x00db, B:110:0x00e1, B:112:0x00e5), top: B:130:0x0007 }] */
    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFrameAvailable(android.graphics.SurfaceTexture r15) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.w2.onFrameAvailable(android.graphics.SurfaceTexture):void");
    }
}
