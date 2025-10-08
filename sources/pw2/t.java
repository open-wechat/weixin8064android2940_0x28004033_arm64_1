package pw2;

import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;

/* loaded from: classes9.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f331340d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(f0 f0Var) {
        super(0);
        this.f331340d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = this.f331340d;
        t0 t0Var = f0Var.f331272a;
        if (t0Var != null) {
            ah0.v.V(new o0((GameLifeConversationUI) t0Var, f0Var.f331273b.v() == 0));
        }
        return oh5.f0.f319900a;
    }
}
