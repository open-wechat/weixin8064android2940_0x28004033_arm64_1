package qp2;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import ph5.d0;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;
import wq4.xq0;
import wq4.zq0;

/* loaded from: classes2.dex */
public class a extends o {

    /* renamed from: t */
    public final LinkedList f338737t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(LinkedList objectIds, al2 al2Var, int i16) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(objectIds, "objectIds");
        this.f338737t = objectIds;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        xq0 xq0Var = new xq0();
        xq0Var.set(2, objectIds);
        i4 i4Var = i4.f235504a;
        xq0Var.set(1, i4Var.b(8755, al2Var));
        xq0Var.set(3, Integer.valueOf(i16));
        xq0Var.set(4, i4Var.m());
        lVar.f66574a = xq0Var;
        zq0 zq0Var = new zq0();
        zq0Var.set(0, new kd());
        kd kdVar = (kd) zq0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = zq0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderbatchloadobject";
        lVar.f66577d = 8755;
        k(lVar.a());
        m2.j("CgiFinderBatchLoadObject", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        zq0 resp = (zq0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList<FinderObject> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObjects(...)");
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        com.tencent.mm.protobuf.f fVar = this.f66557f.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderBatchLoadObjectRequest");
        rq0 rq0Var = (rq0) ((xq0) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        zq0 resp = (zq0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        m2.j("CgiFinderBatchLoadObject", "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " resp=" + resp, null);
    }
}
