package we2;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ni2;
import wq4.pr2;
import wq4.qr2;

/* loaded from: classes2.dex */
public final class j implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ String f391348a;

    /* renamed from: b */
    public final /* synthetic */ pr2 f391349b;

    /* renamed from: c */
    public final /* synthetic */ us4.n f391350c;

    /* renamed from: d */
    public final /* synthetic */ ra f391351d;

    public j(String str, pr2 pr2Var, us4.n nVar, ra raVar) {
        this.f391348a = str;
        this.f391349b = pr2Var;
        this.f391350c = nVar;
        this.f391351d = raVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        u0 u0Var = u0.f391426a;
        StringBuilder sb6 = new StringBuilder("fetchImpl result,resp size=");
        boolean z16 = true;
        sb6.append(((qr2) fVar.f66523d).getList(1).size());
        sb6.append(",tabTYpe=");
        pr2 pr2Var = this.f391349b;
        sb6.append(pr2Var.getInteger(10));
        sb6.append(", pullType=");
        sb6.append(pr2Var.getInteger(5));
        sb6.append(",errType=");
        sb6.append(fVar.f66520a);
        sb6.append(",errCode=");
        sb6.append(fVar.f66521b);
        sb6.append(",errMsg=");
        sb6.append(fVar.f66522c);
        sb6.append('!');
        u0Var.m(this.f391348a, sb6.toString());
        pr2 pr2Var2 = this.f391349b;
        com.tencent.mm.protobuf.f resp = fVar.f66523d;
        kotlin.jvm.internal.o.f(resp, "resp");
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.c cVar = new com.tencent.mm.plugin.finder.megavideo.topstory.flow.c(pr2Var2, (qr2) resp, fVar.f66520a, fVar.f66521b, fVar.f66522c);
        if (fVar.b()) {
            zi2.a aVar = zi2.a.f445003a;
            qr2 qr2Var = cVar.f113981b;
            ni2 ni2Var = (ni2) qr2Var.getCustom(5);
            LinkedList list = qr2Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            aVar.b(ni2Var, list, 7017);
            LinkedList linkedList = new LinkedList();
            LinkedList list2 = qr2Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getObject(...)");
            Iterator it = list2.iterator();
            while (true) {
                boolean z17 = false;
                if (!it.hasNext()) {
                    break;
                }
                FinderObject finderObject = (FinderObject) it.next();
                o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject);
                FinderItem finderItemA = o30Var.a(finderObject, 2097152);
                int integer = pr2Var.getInteger(10);
                if (integer == 23) {
                    linkedList.add(dl2.t.f214868a.o(finderItemA, 4));
                } else if (integer == 24) {
                    linkedList.add(dl2.t.f214868a.o(finderItemA, 11003));
                } else if (integer == 28) {
                    ra raVar = this.f391351d;
                    if (raVar != null && raVar.field_ctrInfo.f404135e == 400000) {
                        linkedList.add(dl2.t.f214868a.o(finderItemA, 4));
                    } else {
                        if (raVar != null && raVar.field_ctrInfo.f404135e == 400001) {
                            z17 = true;
                        }
                        if (z17) {
                            linkedList.add(dl2.t.f214868a.o(finderItemA, 11003));
                        }
                    }
                }
            }
            cVar.setIncrementList(linkedList);
            cVar.setLastBuffer(qr2Var.getByteString(2));
            cVar.setPullType(pr2Var.getInteger(5));
            if (cVar.getErrType() == 0 && cVar.getErrCode() == 0 && qr2Var.getInteger(3) == 0) {
                z16 = false;
            }
            cVar.setHasMore(z16);
            cVar.setRequest(pr2Var);
        }
        this.f391350c.a(cVar);
        return oh5.f0.f319900a;
    }
}
