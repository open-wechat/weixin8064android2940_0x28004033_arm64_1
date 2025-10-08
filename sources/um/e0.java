package um;

import android.content.Intent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f374177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var) {
        super(1);
        this.f374177d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        f0 f0Var = this.f374177d;
        if (dVar != null && (dVar instanceof x25.m)) {
            x25.m mVar = (x25.m) dVar;
            LifecycleScope lifecycleScopeB3 = f0Var.B3();
            if (lifecycleScopeB3 != null) {
                us4.i.d(lifecycleScopeB3, null, new d0(f0Var, mVar, state, null), 1, null);
            }
        }
        x25.a0 a0Var = (x25.a0) state.a(x25.a0.class);
        if (a0Var != null) {
            Intent intent = new Intent();
            intent.putExtra("Select_Contact", x8.c1(a0Var.f419579b, ","));
            f0Var.getActivity().setResult(-1, intent);
            f0Var.getActivity().finish();
        }
        return oh5.f0.f319900a;
    }
}
