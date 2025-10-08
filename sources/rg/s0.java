package rg;

import android.os.Looper;
import android.text.TextUtils;
import android.view.Choreographer;

/* loaded from: classes11.dex */
public final class s0 implements qi.d {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f345388d = oh5.h.b(oh5.i.f319903d, r0.f345382d);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k1 f345389e;

    public s0(k1 k1Var) {
        this.f345389e = k1Var;
    }

    @Override // qi.d
    public void b(String x16, long j16, long j17) {
        kotlin.jvm.internal.o.g(x16, "x");
        boolean z16 = k1.f345319n;
        k1 k1Var = this.f345389e;
        if (k1Var.f436284a.f423264d.f423229s) {
            vi.j.c("Matrix.battery.LooperTaskMonitorFeatureKt", "[" + Thread.currentThread().getName() + ']' + x16, new Object[0]);
        }
        oh5.g gVar = this.f345388d;
        g1 g1Var = (g1) ((ThreadLocal) gVar.getValue()).get();
        if (g1Var != null) {
            ((ThreadLocal) gVar.getValue()).set(null);
            k1.y(k1Var, g1Var);
        }
    }

    @Override // qi.d
    public void c(String x16) throws IllegalAccessException, NoSuchFieldException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(x16, "x");
        boolean z16 = k1.f345319n;
        k1 k1Var = this.f345389e;
        if (k1Var.f436284a.f423264d.f423229s) {
            vi.j.c("Matrix.battery.LooperTaskMonitorFeatureKt", "[" + Thread.currentThread().getName() + ']' + x16, new Object[0]);
        }
        g1 g1VarA = null;
        if (!TextUtils.isEmpty(x16)) {
            try {
                int I = wk5.n0.I(x16, " to Handler (", 0, false, 6, null);
                if (I >= 0) {
                    String strSubstring = x16.substring(I + 13);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    int iM = wk5.n0.M(strSubstring, ") ", 0, false, 6, null);
                    if (iM >= 0) {
                        String strSubstring2 = strSubstring.substring(0, iM);
                        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                        int I2 = wk5.n0.I(strSubstring, "} ", 0, false, 6, null);
                        if (I2 >= 0) {
                            String strSubstring3 = strSubstring.substring(I2 + 2);
                            kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
                            int iM2 = wk5.n0.M(strSubstring3, ": ", 0, false, 6, null);
                            if (iM2 >= 0) {
                                String strSubstring4 = strSubstring3.substring(0, iM2);
                                kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
                                if (wk5.n0.y(strSubstring4, "@", false)) {
                                    strSubstring4 = strSubstring4.substring(0, wk5.n0.I(strSubstring4, "@", 0, false, 6, null));
                                    kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
                                }
                                String strSubstring5 = strSubstring3.substring(iM2 + 2);
                                kotlin.jvm.internal.o.f(strSubstring5, "substring(...)");
                                g1VarA = g1.f345286f.a(strSubstring2, strSubstring4, Integer.parseInt(strSubstring5), null);
                            }
                        }
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.LooperTaskMonitorFeatureKt", e16, "deconstructTask failed: ".concat(x16), new Object[0]);
            }
        }
        if (g1VarA != null) {
            if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper()) && kotlin.jvm.internal.o.b(g1VarA.f345290b, "android.view.Choreographer$FrameDisplayEventReceiver")) {
                i0 i0Var = i0.f345307a;
                Choreographer choreographer = Choreographer.getInstance();
                kotlin.jvm.internal.o.f(choreographer, "getInstance(...)");
                i0Var.b(choreographer);
            }
            ((ThreadLocal) this.f345388d.getValue()).set(g1VarA);
            k1.z(k1Var, g1VarA);
        }
    }

    @Override // qi.d
    public boolean isValid() {
        boolean z16;
        k1 k1Var = this.f345389e;
        boolean z17 = k1.f345319n;
        xg.f0 f0Var = k1Var.f436284a;
        f0Var.getClass();
        synchronized (xg.f0.class) {
            z16 = f0Var.f423270m;
        }
        return z16;
    }
}
