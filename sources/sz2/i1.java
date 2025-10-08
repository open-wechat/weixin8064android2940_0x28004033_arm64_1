package sz2;

import android.content.Intent;

/* loaded from: classes.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f359887d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(j1 j1Var) {
        super(1);
        this.f359887d = j1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.a0 a0Var = (x25.a0) state.a(x25.a0.class);
        if (a0Var != null) {
            Intent intent = new Intent();
            intent.putExtra("Select_Contact", ph5.n0.e0(a0Var.f419579b, ",", null, null, 0, null, null, 62, null));
            j1 j1Var = this.f359887d;
            j1Var.getActivity().setResult(-1, intent);
            j1Var.getActivity().finish();
        }
        return oh5.f0.f319900a;
    }
}
