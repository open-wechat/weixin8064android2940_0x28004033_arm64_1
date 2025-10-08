package ee2;

import com.tencent.mm.plugin.finder.live.plugin.aa0;
import com.tencent.mm.plugin.finder.live.plugin.ah;
import com.tencent.mm.plugin.finder.live.plugin.eh;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import wq4.tx3;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220630d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r2 r2Var) {
        super(2);
        this.f220630d = r2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        tx3 tx3Var = (tx3) obj;
        tx3 tx3Var2 = (tx3) obj2;
        r2 r2Var = this.f220630d;
        za0 za0Var = r2Var.f220698k;
        if (za0Var != null) {
            ah0.v.V(new aa0(za0Var, tx3Var));
        }
        eh ehVar = r2Var.f220687d0;
        if (ehVar != null) {
            ah0.v.V(new ah(ehVar, tx3Var2));
        }
        return oh5.f0.f319900a;
    }
}
