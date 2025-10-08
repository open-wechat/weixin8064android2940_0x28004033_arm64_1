package gv;

import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$SampleRate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes8.dex */
public final class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fv.x f256262d;

    /* renamed from: e */
    public final /* synthetic */ f0 f256263e;

    public e0(fv.x xVar, f0 f0Var) {
        this.f256262d = xVar;
        this.f256263e = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j23.e0 e0Var;
        lf0.g gVar = new lf0.g();
        f0 f0Var = this.f256263e;
        gVar.o("bizExist", f0Var.f256284e != null ? 1 : 0);
        v0 v0Var = f0Var.f256284e;
        gVar.h("bizStatus", (v0Var == null || (e0Var = v0Var.f327887g) == null) ? null : Integer.valueOf(((p23.r0) e0Var).f323893n));
        gVar.r("isProcessExist", x8.R0(a3.f181960a, z9.f182655g));
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        fv.x xVar = fv.x.f233753f;
        fv.x xVar2 = this.f256262d;
        if (xVar2 == xVar) {
            ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicBrandResortMbEnv", 1, string, IMagicBrushMonitor$SampleRate.OneThousandth.getValue());
        } else if (xVar2 == fv.x.f233754g) {
            ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicBrandResortMbEnv", 0, string, IMagicBrushMonitor$SampleRate.OneThousandth.getValue());
        }
    }
}
