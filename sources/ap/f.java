package ap;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.rq0;
import wq4.ys0;
import wq4.zs0;

/* loaded from: classes2.dex */
public final class f implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f8356a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f8357b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f8358c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8359d;

    public f(di5.l lVar, di5.l lVar2, i iVar, int i16) {
        this.f8356a = lVar;
        this.f8357b = lVar2;
        this.f8358c = iVar;
        this.f8359d = i16;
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
            ys0 ys0Var = fVar2 instanceof ys0 ? (ys0) fVar2 : null;
            long j16 = (ys0Var == null || (rq0Var = (rq0) ys0Var.getCustom(1)) == null) ? 0L : rq0Var.getLong(5);
            LinkedList<FinderObject> list = ((zs0) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (FinderObject finderObject : list) {
                o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject);
                arrayList.add(o30Var.a(finderObject, 0));
            }
            i iVar = this.f8358c;
            int i17 = this.f8359d;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FinderItem finderItem = (FinderItem) it.next();
                iVar.ma(finderItem, i17, i16, j16);
                iVar.ma(finderItem, 355, i16, j16);
            }
            di5.l lVar = this.f8356a;
            if (lVar != null) {
                com.tencent.mm.protobuf.f fVar3 = fVar.f66523d;
                kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderColumnFlowResp");
                lVar.invoke((zs0) fVar3);
                return f0Var;
            }
        } else {
            di5.l lVar2 = this.f8357b;
            if (lVar2 != null) {
                lVar2.invoke(fVar);
                return f0Var;
            }
        }
        return null;
    }
}
