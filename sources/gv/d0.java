package gv;

import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$SampleRate;
import java.util.LinkedList;
import yt.p2;

/* loaded from: classes8.dex */
public final class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f256259d;

    /* renamed from: e */
    public final /* synthetic */ f0 f256260e;

    public d0(String str, f0 f0Var) {
        this.f256259d = str;
        this.f256260e = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j23.e0 e0Var;
        if (kotlin.jvm.internal.o.b(this.f256259d, "brandServiceBoxClick")) {
            int i16 = com.tencent.mm.storage.i1.f183472b;
            y33.i iVar = (y33.i) bv4.n0.c(y33.i.class);
            String strValueOf = String.valueOf(i16);
            IMagicBrushMonitor$SampleRate iMagicBrushMonitor$SampleRate = IMagicBrushMonitor$SampleRate.OneThousandth;
            iVar.xb("MagicAdBrandServiceEnterByClick", 1, strValueOf, iMagicBrushMonitor$SampleRate.getValue());
            ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicAdBrandServiceCardNum", ((LinkedList) ((av.b) ((p2) bv4.n0.c(p2.class))).aa(1)).size(), String.valueOf(i16), iMagicBrushMonitor$SampleRate.getValue());
            bv4.m mVarC = bv4.n0.c(y33.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y33.i iVar2 = (y33.i) mVarC;
            v0 v0Var = this.f256260e.f256284e;
            y33.i.J7(iVar2, "MagicAdBrandServiceStatusOnClick", (v0Var == null || (e0Var = v0Var.f327887g) == null) ? 0 : ((p23.r0) e0Var).f323893n, String.valueOf(i16), 0.0f, 8, null);
        }
    }
}
