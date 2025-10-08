package c14;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import nt0.w1;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public class b extends y55.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f19039a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(cVar);
        this.f19039a = cVar;
    }

    @Override // y55.d
    public Object a() {
        d3 d3VarN;
        SnsMethodCalculate.markStartTimeMs("resolve", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor$2");
        SnsMethodCalculate.markStartTimeMs("resolve", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor$2");
        m2.j("MicroMsg.SnsTimelineInteractor", "SnsTimelineInteractor index %s", h.class);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        c cVar = this.f19039a;
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getHeaderInfoStruct", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        h hVar = new h();
        cVar.f19044u = cVar.f430116o.a("sns_source", 0);
        String strB = cVar.f430116o.b("sns_userName");
        cVar.f19040q = strB;
        if (strB == null) {
            cVar.f19040q = "";
        }
        j1.i();
        cVar.f19042s = ((u1) ((i3) j1.s(i3.class))).fa().h(cVar.f19040q);
        String strS = w1.s();
        cVar.f19041r = strS;
        cVar.f19043t = x8.D0(strS, cVar.f19040q);
        h7 h7VarTa = l4.Ta();
        String strB2 = cVar.f430116o.b("sns_signature");
        if (strB2 == null) {
            strB2 = "";
        }
        String strB3 = cVar.f430116o.b("sns_nickName");
        if (strB3 == null) {
            strB3 = "";
        }
        String str = cVar.f19040q;
        if (str == null || str.equals("")) {
            d3VarN = ((o3) h7VarTa).n(cVar.f19041r, true);
        } else {
            d3VarN = ((o3) h7VarTa).n(cVar.f19040q, true);
        }
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
            strB2 = d3VarN.V;
            strB3 = d3VarN.k2();
            m2.j("MicroMsg.SnsTimelineInteractor", "contact:user[%s] id[%d] nickname[%s]", d3VarN.h1(), Integer.valueOf((int) d3VarN.f61774x2), strB3);
        }
        hVar.f19055a = cVar.f19040q;
        hVar.f19056b = cVar.f19041r;
        hVar.f19059e = cVar.f19042s;
        hVar.f19060f = cVar.f19043t;
        hVar.f19061g = cVar.f19044u;
        hVar.f19057c = strB3;
        hVar.f19058d = strB2;
        SnsMethodCalculate.markEndTimeMs("getHeaderInfoStruct", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        SnsMethodCalculate.markEndTimeMs("resolve", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor$2");
        SnsMethodCalculate.markEndTimeMs("resolve", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor$2");
        return hVar;
    }
}
