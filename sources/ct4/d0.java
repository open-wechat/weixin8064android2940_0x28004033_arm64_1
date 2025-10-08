package ct4;

import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;

/* loaded from: classes7.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f205960d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var) {
        super(1);
        this.f205960d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z state = (z) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null) {
            f0 f0Var = this.f205960d;
            if (kotlin.jvm.internal.o.b(f0Var.f205966c, dVar.getClass())) {
                us4.i.d((SequenceLifecycleScope) ((oh5.n) f0Var.f205965b).getValue(), null, new c0(f0Var, state, dVar, null), 1, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
