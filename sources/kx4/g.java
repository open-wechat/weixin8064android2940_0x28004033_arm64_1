package kx4;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.eu;
import gf5.fu;
import kotlin.jvm.internal.q;
import nt0.n8;
import nx.w0;
import nx.x0;
import nx0.g1;
import oh5.f0;
import ox.h2;
import wk5.h0;

/* loaded from: classes4.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f294529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar) {
        super(0);
        this.f294529d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        Integer numG;
        pt0.f fVarP = n8.b().p();
        l lVar = this.f294529d;
        String strC = fVarP.c(lVar.f186947d.v(), "showtype");
        int iIntValue = (strC == null || (numG = h0.g(strC)) == null) ? 0 : numG.intValue();
        boolean zF = n8.b().p().f(lVar.f186947d.v());
        h2 h2Var = (h2) n0.c(h2.class);
        String strV = lVar.f186947d.v();
        int iC = g1.c(lVar.f186947d.v());
        ((x0) h2Var).getClass();
        eu euVar = new eu();
        euVar.f239719d = strV;
        boolean[] zArr = euVar.f239723h;
        zArr[2] = true;
        euVar.f239721f = iIntValue;
        zArr[4] = true;
        euVar.f239720e = zF ? 1 : 0;
        zArr[3] = true;
        euVar.f239722g = iC;
        zArr[5] = true;
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = euVar;
        lVar2.f66575b = new fu();
        lVar2.f66576c = "/cgi-bin/mmbiz-bin/mmeccommkf_customer_service_banner";
        lVar2.f66577d = 25520;
        m2.j("MicroMsg.MMEcsReportService", "reportBanner, bannerShowType: " + iIntValue + ", bannerStatus: " + (zF ? 1 : 0) + ", bannerSource: " + iC, null);
        ((z30.i) ((x) n0.c(x.class))).aa(lVar2.a(), w0.f314995a);
        return f0.f319900a;
    }
}
