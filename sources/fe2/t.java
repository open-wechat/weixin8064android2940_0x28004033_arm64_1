package fe2;

import com.tencent.mm.plugin.finder.live.plugin.aa0;
import com.tencent.mm.plugin.finder.live.plugin.ah;
import com.tencent.mm.plugin.finder.live.plugin.eh;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import wq4.tx3;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228324d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(l5 l5Var) {
        super(2);
        this.f228324d = l5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        tx3 tx3Var = (tx3) obj;
        tx3 tx3Var2 = (tx3) obj2;
        l5 l5Var = this.f228324d;
        za0 za0Var = l5Var.f228187o;
        if (za0Var != null) {
            ah0.v.V(new aa0(za0Var, tx3Var));
        }
        eh ehVar = l5Var.U0;
        if (ehVar != null) {
            ah0.v.V(new ah(ehVar, tx3Var2));
        }
        return oh5.f0.f319900a;
    }
}
