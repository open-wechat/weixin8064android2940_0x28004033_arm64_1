package fe2;

import com.tencent.mm.plugin.finder.live.plugin.dg0;
import com.tencent.mm.plugin.finder.live.plugin.fg0;
import com.tencent.mm.plugin.finder.live.plugin.ld0;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(l5 l5Var) {
        super(0);
        this.f228088d = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228088d;
        ((zd2.d4) l5Var.c(zd2.d4.class)).C = 0;
        fg0 fg0Var = l5Var.f228176k0;
        if (fg0Var != null) {
            ah0.v.V(new dg0(fg0Var));
        }
        ld0 ld0Var = l5Var.f228200s0;
        if (ld0Var != null) {
            ld0Var.B1();
        }
        return oh5.f0.f319900a;
    }
}
