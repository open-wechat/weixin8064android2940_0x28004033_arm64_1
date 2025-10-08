package y62;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class ml extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ nl f431272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml(nl nlVar) {
        super(0);
        this.f431272d = nlVar;
    }

    @Override // di5.a
    public Object invoke() {
        od2.i2 i2Var;
        nl nlVar = this.f431272d;
        com.tencent.mm.plugin.finder.live.plugin.vf vfVar = (com.tencent.mm.plugin.finder.live.plugin.vf) nlVar.E3(com.tencent.mm.plugin.finder.live.plugin.vf.class);
        if (vfVar != null && (i2Var = vfVar.F) != null) {
            List list = ((zd2.t4) nlVar.business(zd2.t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            ArrayList arrayList = i2Var.f318257m;
            arrayList.clear();
            arrayList.addAll(list);
            i2Var.notifyDataSetChanged();
        }
        com.tencent.mm.plugin.finder.live.plugin.vf vfVar2 = (com.tencent.mm.plugin.finder.live.plugin.vf) nlVar.E3(com.tencent.mm.plugin.finder.live.plugin.vf.class);
        if (vfVar2 != null) {
            com.tencent.mm.plugin.finder.live.plugin.vf.x1(vfVar2, null, 0, 3, null);
        }
        return oh5.f0.f319900a;
    }
}
