package e35;

import android.content.Intent;
import oh5.f0;
import x25.a0;
import x25.d0;
import x25.e0;
import x25.l0;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f218340d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(1);
        this.f218340d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.f fVarD3;
        ft4.e eVar;
        l0 state = (l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        p pVar = this.f218340d;
        if (dVar != null && (dVar instanceof d0) && (eVar = ((d0) dVar).f233568a) != null && (eVar instanceof e0)) {
            Intent intent = new Intent();
            intent.putExtra("KSelectUserList", ((e0) eVar).f419586a.toByteArray());
            pVar.getActivity().setResult(-1, intent);
            pVar.getActivity().finish();
        }
        a0 a0Var = (a0) state.a(a0.class);
        if (a0Var != null && (fVarD3 = pVar.D3()) != null) {
            fVarD3.v(new d0(a0Var.f419579b));
        }
        return f0.f319900a;
    }
}
