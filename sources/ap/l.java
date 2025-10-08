package ap;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.al2;
import wq4.rq0;
import wq4.xq0;
import wq4.zq0;

/* loaded from: classes2.dex */
public final class l implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f8389a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f8390b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f8391c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ al2 f8392d;

    public l(di5.l lVar, di5.l lVar2, i iVar, al2 al2Var) {
        this.f8389a = lVar;
        this.f8390b = lVar2;
        this.f8391c = iVar;
        this.f8392d = al2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        rq0 rq0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean zB = fVar.b();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zB) {
            com.tencent.mm.modelbase.o oVar = fVar.f66525f.f66557f;
            int i16 = oVar.f66623d;
            com.tencent.mm.protobuf.f fVar2 = oVar.f66620a.f66594a;
            xq0 xq0Var = fVar2 instanceof xq0 ? (xq0) fVar2 : null;
            long j16 = (xq0Var == null || (rq0Var = (rq0) xq0Var.getCustom(1)) == null) ? 0L : rq0Var.getLong(5);
            LinkedList<FinderObject> list = ((zq0) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getObjects(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (FinderObject finderObject : list) {
                o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject);
                arrayList.add(o30Var.a(finderObject, 0));
            }
            this.f8391c.ya(arrayList, this.f8392d.getInteger(5), i16, j16);
            di5.l lVar = this.f8389a;
            if (lVar != null) {
                com.tencent.mm.protobuf.f resp = fVar.f66523d;
                kotlin.jvm.internal.o.f(resp, "resp");
                lVar.invoke(resp);
                return f0Var;
            }
        } else {
            di5.l lVar2 = this.f8390b;
            if (lVar2 != null) {
                lVar2.invoke(fVar);
                return f0Var;
            }
        }
        return null;
    }
}
