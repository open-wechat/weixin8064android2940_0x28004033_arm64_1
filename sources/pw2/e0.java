package pw2;

import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import java.util.List;

/* loaded from: classes9.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ f0 f331268d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var) {
        super(2);
        this.f331268d = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t0 t0Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List result = (List) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        f0 f0Var = this.f331268d;
        if (zBooleanValue) {
            j jVar = f0Var.f331273b;
            jVar.getClass();
            ah0.v.V(new i(jVar, result));
            t0 t0Var2 = f0Var.f331272a;
            if (t0Var2 != null) {
                ((GameLifeConversationUI) t0Var2).K6().f284447e.N(result.size());
            }
            if (result.size() < 10 && (t0Var = f0Var.f331272a) != null) {
                ((GameLifeConversationUI) t0Var).f133538i = false;
            }
        } else {
            t0 t0Var3 = f0Var.f331272a;
            if (t0Var3 != null) {
                ah0.v.V(new l0((GameLifeConversationUI) t0Var3));
            }
        }
        return oh5.f0.f319900a;
    }
}
