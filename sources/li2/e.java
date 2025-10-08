package li2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.kd;
import wq4.oh5;
import wq4.wc0;
import wq4.xc0;

/* loaded from: classes3.dex */
public final class e extends j {

    /* renamed from: t */
    public final String f298281t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String query, int i16, int i17, boolean z16, String appId, int i18, i iVar) {
        super(null, null, 2, null);
        z16 = (i18 & 8) != 0 ? true : z16;
        appId = (i18 & 16) != 0 ? "" : appId;
        o.g(query, "query");
        o.g(appId, "appId");
        this.f298281t = "Finder.CgiFinderLiveEcCustomerGetOrderList";
        wc0 wc0Var = new wc0();
        wc0Var.set(1, query);
        wc0Var.set(3, Integer.valueOf(i17));
        wc0Var.set(4, Integer.valueOf(i16));
        wc0Var.set(5, Boolean.valueOf(z16));
        wc0Var.set(6, appId);
        l lVar = new l();
        lVar.f66574a = wc0Var;
        xc0 xc0Var = new xc0();
        xc0Var.set(0, new kd());
        kd kdVar = (kd) xc0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = xc0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/eccustomersearchorderlist";
        lVar.f66577d = 6881;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveEcCustomerGetOrderList", "init query:" + query + ", pageSize:" + i17 + ", lastOffset:" + i16, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, f fVar, n1 n1Var) {
        xc0 resp = (xc0) fVar;
        o.g(resp, "resp");
        m2.j(this.f298281t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
