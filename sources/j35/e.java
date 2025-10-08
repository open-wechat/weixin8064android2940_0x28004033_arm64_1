package j35;

import android.content.Intent;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f276540d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(1);
        this.f276540d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.f fVarD3;
        ft4.e eVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        f fVar = this.f276540d;
        if (dVar != null && (dVar instanceof x25.d0) && (eVar = ((x25.d0) dVar).f233568a) != null && (eVar instanceof x25.e0)) {
            Intent intent = new Intent();
            intent.putExtra("KSelectUserList", ((x25.e0) eVar).f419586a.toByteArray());
            fVar.getActivity().setResult(-1, intent);
            fVar.getActivity().finish();
        }
        x25.a0 a0Var = (x25.a0) state.a(x25.a0.class);
        if (a0Var != null && (fVarD3 = fVar.D3()) != null) {
            fVarD3.v(new x25.d0(a0Var.f419579b));
        }
        return oh5.f0.f319900a;
    }
}
