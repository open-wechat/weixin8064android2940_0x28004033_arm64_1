package ap;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.hj2;
import wq4.rq0;
import wq4.xq0;

/* loaded from: classes2.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f8380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f8381e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f8382f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8383g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(di5.l lVar, di5.l lVar2, i iVar, int i16) {
        super(1);
        this.f8380d = lVar;
        this.f8381e = lVar2;
        this.f8382f = iVar;
        this.f8383g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rq0 rq0Var;
        com.tencent.mm.modelbase.o oVar;
        com.tencent.mm.modelbase.o oVar2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        hj2 hj2Var = fVar != null ? (hj2) fVar.f66523d : null;
        boolean z16 = fVar != null && fVar.b();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16 || hj2Var == null) {
            di5.l lVar = this.f8381e;
            if (lVar == null) {
                return null;
            }
            lVar.invoke(fVar);
        } else {
            com.tencent.mm.modelbase.i iVar = fVar.f66525f;
            int i16 = (iVar == null || (oVar2 = iVar.f66557f) == null) ? 0 : oVar2.f66623d;
            com.tencent.mm.protobuf.f fVar2 = (iVar == null || (oVar = iVar.f66557f) == null) ? null : oVar.f66620a.f66594a;
            xq0 xq0Var = fVar2 instanceof xq0 ? (xq0) fVar2 : null;
            long j16 = (xq0Var == null || (rq0Var = (rq0) xq0Var.getCustom(1)) == null) ? 0L : rq0Var.getLong(5);
            LinkedList<FinderObject> list = ((hj2) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (FinderObject finderObject : list) {
                o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject);
                arrayList.add(o30Var.a(finderObject, 0));
            }
            this.f8382f.ya(arrayList, this.f8383g, i16, j16);
            di5.l lVar2 = this.f8380d;
            if (lVar2 == null) {
                return null;
            }
            lVar2.invoke(hj2Var);
        }
        return f0Var;
    }
}
