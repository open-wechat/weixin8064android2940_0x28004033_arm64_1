package u32;

import android.content.Context;
import wq4.ft0;
import wq4.n04;

/* loaded from: classes2.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f369425d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(c75.s0 s0Var) {
        super(1);
        this.f369425d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n04 it = (n04) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        c75.s0 s0Var = this.f369425d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Ka(context, s0Var.getAdapterPosition(), (ft0) it.getCustom(2));
        return oh5.f0.f319900a;
    }
}
