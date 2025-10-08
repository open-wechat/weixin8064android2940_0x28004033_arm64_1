package sz2;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o0 f359898d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(o0 o0Var) {
        super(1);
        this.f359898d = o0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.m)) {
            x25.m mVar = (x25.m) dVar;
            o0 o0Var = this.f359898d;
            LifecycleScope lifecycleScopeB3 = o0Var.B3();
            if (lifecycleScopeB3 != null) {
                us4.i.d(lifecycleScopeB3, null, new g0(o0Var, mVar, null), 1, null);
            }
            LifecycleScope lifecycleScopeB32 = o0Var.B3();
            if (lifecycleScopeB32 != null) {
                us4.i.d(lifecycleScopeB32, null, new j0(o0Var, mVar, null), 1, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
