package o73;

import android.os.Looper;
import bv4.n0;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.mmfg.MMFG;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.Buffer;
import lc0.a0;
import wm4.a3;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f317168a = new l();

    /* renamed from: b, reason: collision with root package name */
    public static volatile long f317169b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f317170c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile boolean f317171d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile boolean f317172e;

    /* renamed from: f, reason: collision with root package name */
    public static final Runnable f317173f;

    /* renamed from: g, reason: collision with root package name */
    public static final q3 f317174g;

    static {
        ProcessExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new c());
        f317173f = k.f317167d;
        f317174g = new q3(Looper.getMainLooper());
    }

    public static final float[] a(l lVar, long j16, Buffer buffer, int i16, int i17) {
        lVar.getClass();
        if (j16 == 0) {
            m2.e("MicroMsg.MMFGWrapper", "ptr is null", null);
            return new float[0];
        }
        float[] fArrNProcess = MMFG.nProcess(j16, buffer, i16, i17);
        kotlin.jvm.internal.o.f(fArrNProcess, "nProcess(...)");
        return fArrNProcess;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0128 -> B:20:0x0130). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(o73.l r22, java.lang.String r23, float[] r24, kotlin.coroutines.Continuation r25) throws java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o73.l.b(o73.l, java.lang.String, float[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean d() {
        m2.j("MicroMsg.MMFGWrapper", "makeSureInit: mmfgPtr=" + f317169b, null);
        l lVar = f317168a;
        q3 q3Var = f317174g;
        Runnable runnable = f317173f;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 180000L);
        if (f317169b != 0) {
            return true;
        }
        ((kc0.k) ((a0) n0.c(a0.class))).getClass();
        a3 a3Var = a3.f393682a;
        String strF = a3Var.f("MODEL_MMFG1");
        String strF2 = a3Var.f("MODEL_MMFG2");
        m2.j("MicroMsg.MMFGWrapper", "modelPath1:" + strF, null);
        m2.j("MicroMsg.MMFGWrapper", "modelPath2:" + strF2, null);
        if (x8.N0(strF, strF2)) {
            m2.e("MicroMsg.MMFGWrapper", "model Path null!", null);
            return false;
        }
        synchronized (lVar) {
            if (f317169b == 0) {
                f317169b = MMFG.nInit(strF, strF2);
                m2.j("MicroMsg.MMFGWrapper", "MMFG.nInit: mmfgPtr=" + f317169b, null);
            }
        }
        return f317169b != 0;
    }

    public final void c() {
        m2.j("MicroMsg.MMFGWrapper", "delayRelease", null);
        q3 q3Var = f317174g;
        Runnable runnable = f317173f;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 3000L);
    }
}
