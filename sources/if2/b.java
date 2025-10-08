package if2;

import cl2.k;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.d0;
import qp2.j;
import wq4.al2;
import wq4.in0;
import wq4.jn0;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;
import wq4.wm6;

/* loaded from: classes2.dex */
public final class b extends j {

    /* renamed from: t */
    public final in0 f269758t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(al2 contextObj, String str, String str2, int i16) {
        super(null, null, 3, null);
        o.g(contextObj, "contextObj");
        in0 in0Var = new in0();
        this.f269758t = in0Var;
        in0Var.f401740d = i4.f235504a.b(7023, contextObj);
        in0Var.f401741e = str;
        in0Var.f401742f = str2;
        in0Var.f401743g = i16;
        l lVar = new l();
        lVar.f66574a = in0Var;
        jn0 jn0Var = new jn0();
        jn0Var.setBaseResponse(new kd());
        kd baseResponse = jn0Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = jn0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/fetchfindermembershipdetailinfo";
        lVar.f66577d = 7023;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        LinkedList<FinderObject> linkedList;
        jn0 resp = (jn0) fVar;
        o.g(resp, "resp");
        m2.j("Cgi.FinderFetchMemberShipDetailInfoCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + " memberStatus=" + resp.f402546d + " visitorStatus=" + Integer.valueOf(resp.f402549g), null);
        wm6 wm6Var = resp.f402551i;
        if (wm6Var == null || (linkedList = wm6Var.f413547e) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
        for (FinderObject finderObject : linkedList) {
            o30 o30Var = FinderItem.Companion;
            o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FinderItem finderItem = (FinderItem) it.next();
            k kVar = k.f24702a;
            int i18 = this.f66557f.f66623d;
            rq0 rq0Var = this.f269758t.f401740d;
            kVar.n(finderItem, new cl2.i(i18, rq0Var != null ? rq0Var.getLong(5) : 0L));
        }
    }
}
