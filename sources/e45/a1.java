package e45;

import android.content.Intent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f218504d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(b1 b1Var) {
        super(1);
        this.f218504d = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.a0 a0Var = (x25.a0) state.a(x25.a0.class);
        b1 b1Var = this.f218504d;
        if (a0Var != null) {
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_User", x8.c1(a0Var.f419579b, ","));
            intent.putExtra("label_source", state.f419603e);
            intent.putExtra("Is_Chatroom", a0Var.f419580c == 1);
            intent.putExtra("scene_from", 13);
            b1Var.getActivity().setResult(-1, intent);
            b1Var.getActivity().finish();
        }
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.m)) {
            x25.m mVar = (x25.m) dVar;
            LifecycleScope lifecycleScopeB3 = b1Var.B3();
            if (lifecycleScopeB3 != null) {
                us4.i.d(lifecycleScopeB3, null, new w0(state, b1Var, mVar, null), 1, null);
            }
            LifecycleScope lifecycleScopeB32 = b1Var.B3();
            if (lifecycleScopeB32 != null) {
                us4.i.d(lifecycleScopeB32, null, new z0(b1Var, mVar, state, null), 1, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
