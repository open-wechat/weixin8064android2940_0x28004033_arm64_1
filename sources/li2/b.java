package li2;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.n0;
import qp2.j;
import rg0.j1;
import wq4.kd;
import wq4.oc0;
import wq4.oh5;
import wq4.pc0;

/* loaded from: classes2.dex */
public final class b extends j {

    /* renamed from: u, reason: collision with root package name */
    public static final a f298277u = new a(null);

    /* renamed from: t, reason: collision with root package name */
    public final String f298278t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String filterAppId) {
        super(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
        o.g(filterAppId, "filterAppId");
        this.f298278t = "Finder.CgiFinderLiveEcCustomerGetAllTabOrderCnt";
        oc0 oc0Var = new oc0();
        oc0Var.set(1, filterAppId);
        l lVar = new l();
        lVar.f66574a = oc0Var;
        pc0 pc0Var = new pc0();
        pc0Var.set(0, new kd());
        kd kdVar = (kd) pc0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = pc0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/eccustomergettabordercnt";
        lVar.f66577d = 6247;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveEcCustomerGetAllTabOrderCnt", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, f fVar, n1 n1Var) {
        pc0 resp = (pc0) fVar;
        o.g(resp, "resp");
        String str2 = "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ';
        String str3 = this.f298278t;
        m2.j(str3, str2, null);
        if (i16 == 0 && i17 == 0) {
            if (resp.getList(1) == null) {
                j1.u().d().x(y2.USERINFO_MY_FINDER_ORDER_TAB_COUNTS_STRING_SYNC, "");
                return;
            }
            LinkedList list = resp.getList(1);
            o.f(list, "getCnts(...)");
            m2.j(str3, "count :".concat(n0.e0(list, ",", null, null, 0, null, null, 62, null)), null);
            j1.u().d().x(y2.USERINFO_MY_FINDER_ORDER_TAB_COUNTS_STRING_SYNC, x8.l(resp.toByteArray()));
        }
    }
}
