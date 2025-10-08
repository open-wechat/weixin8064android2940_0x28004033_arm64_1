package y62;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.b52;
import wq4.kr2;
import wq4.lk2;
import wq4.rj1;

/* loaded from: classes9.dex */
public final class hr extends qb2.y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ir f430847b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(ir irVar, Class cls) {
        super(cls);
        this.f430847b = irVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        b52 result = (b52) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        LinkedList list = result.getList(0);
        kotlin.jvm.internal.o.f(list, "getReddot_infos(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lk2 lk2Var = (lk2) ((rj1) it.next()).getCustom(0);
            if (lk2Var != null) {
                String str = this.f430847b.f430925m;
                LinkedList show_infos = lk2Var.f404137g;
                kotlin.jvm.internal.o.f(show_infos, "show_infos");
                ArrayList arrayList = new ArrayList(ph5.d0.q(show_infos, 10));
                Iterator it5 = show_infos.iterator();
                while (it5.hasNext()) {
                    arrayList.add(((kr2) it5.next()).f403377i);
                }
                arrayList.toString();
                pp2.z8.u0(((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), lk2Var, "FinderLiveSync", null, true, null, 20, null);
            }
        }
    }
}
