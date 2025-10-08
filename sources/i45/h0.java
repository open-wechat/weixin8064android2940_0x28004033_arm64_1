package i45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i0 f266907d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var) {
        super(1);
        this.f266907d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.m)) {
            x25.m mVar = (x25.m) dVar;
            i0 i0Var = this.f266907d;
            LifecycleScope lifecycleScopeB3 = i0Var.B3();
            if (lifecycleScopeB3 != null) {
                us4.i.d(lifecycleScopeB3, null, new x(i0Var, mVar, null), 1, null);
            }
            LifecycleScope lifecycleScopeB32 = i0Var.B3();
            if (lifecycleScopeB32 != null) {
                us4.i.d(lifecycleScopeB32, null, new a0(i0Var, mVar, null), 1, null);
            }
            LifecycleScope lifecycleScopeB33 = i0Var.B3();
            if (lifecycleScopeB33 != null) {
                us4.i.d(lifecycleScopeB33, null, new d0(i0Var, mVar, state, null), 1, null);
            }
            LifecycleScope lifecycleScopeB34 = i0Var.B3();
            if (lifecycleScopeB34 != null) {
                us4.i.d(lifecycleScopeB34, null, new g0(i0Var, mVar, state, null), 1, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
