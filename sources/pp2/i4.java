package pp2;

import wq4.s12;
import wq4.vp3;

/* loaded from: classes7.dex */
public abstract class i4 {
    public static final s12 a(dn4.m mVar) {
        String coverUrl;
        String strK;
        String strM;
        kotlin.jvm.internal.o.g(mVar, "<this>");
        s12 s12Var = new s12();
        s12Var.set(0, mVar.C());
        s12Var.set(1, mVar.getFinderUsername());
        s12Var.set(2, mVar.E());
        s12Var.set(3, mVar.getNickname());
        s12Var.set(4, mVar.u());
        dn4.n nVarO = mVar.O();
        String str = "";
        if (nVarO == null || (coverUrl = nVarO.getCoverUrl()) == null) {
            coverUrl = "";
        }
        String strR = wk5.i0.r(coverUrl, "&amp;", "&", false);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        s12Var.set(5, strR);
        dn4.n nVarO2 = mVar.O();
        s12Var.set(7, Float.valueOf(nVarO2 != null ? nVarO2.getHeight() : 0.0f));
        dn4.n nVarO3 = mVar.O();
        s12Var.set(6, Float.valueOf(nVarO3 != null ? nVarO3.getWidth() : 0.0f));
        s12Var.set(11, mVar.getHeadUrl());
        s12Var.set(12, mVar.D());
        s12Var.set(13, Integer.valueOf(mVar.getLiveStatus()));
        s12Var.set(15, Integer.valueOf(mVar.getSourceType()));
        if (s12Var.getInteger(15) == 0) {
            s12Var.set(15, Integer.valueOf(mVar.L()));
        }
        s12Var.set(18, Integer.valueOf(mVar.getAuthIconType()));
        if (s12Var.getInteger(18) == 0) {
            s12Var.set(18, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1(mVar.k(), 0)));
        }
        s12Var.set(17, mVar.getAuthIconUrl());
        s12Var.set(19, Integer.valueOf(mVar.m()));
        s12Var.set(20, mVar.getBizUsername());
        s12Var.set(21, mVar.getBizNickname());
        s12Var.set(22, Integer.valueOf(mVar.p()));
        s12Var.set(25, mVar.K());
        s12Var.set(26, mVar.M());
        s12Var.set(27, mVar.o());
        s12Var.set(28, mVar.Q());
        s12Var.set(29, mVar.A());
        s12Var.set(30, mVar.y());
        s12Var.set(31, mVar.z());
        s12Var.set(32, mVar.P());
        s12Var.set(33, mVar.B());
        s12Var.set(34, mVar.U());
        s12Var.set(35, Integer.valueOf(mVar.t()));
        s12Var.set(36, mVar.s());
        s12Var.set(37, mVar.r());
        s12Var.set(38, Integer.valueOf(mVar.J()));
        s12Var.set(39, Integer.valueOf(mVar.R()));
        s12Var.set(40, mVar.W());
        s12Var.set(41, mVar.H());
        s12Var.set(42, mVar.x());
        s12Var.set(44, Integer.valueOf(mVar.S()));
        if (s12Var.getInteger(13) != 1 && s12Var.getInteger(13) != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderShareParser", "[parseFinderLive] shareObject.liveStatus = " + s12Var.getInteger(13), null);
            s12Var.set(13, 1);
        }
        s12Var.set(14, Integer.valueOf(mVar.getExtFlag()));
        s12Var.set(16, mVar.w());
        dn4.o oVarG = mVar.G();
        if (oVarG == null || (strK = oVarG.k()) == null) {
            strK = "";
        }
        dn4.o oVarG2 = mVar.G();
        if (oVarG2 != null && (strM = oVarG2.m()) != null) {
            str = strM;
        }
        vp3 vp3Var = new vp3();
        vp3Var.set(0, strK);
        vp3Var.set(1, str);
        s12Var.set(43, vp3Var);
        return s12Var;
    }
}
