package ax4;

import android.content.Intent;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import x25.a0;
import x25.d0;
import x25.e0;
import x25.l0;

/* loaded from: classes.dex */
public final class j extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f10286d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(1);
        this.f10286d = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.f fVarD3;
        ft4.e eVar;
        l0 state = (l0) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        k kVar = this.f10286d;
        if (dVar != null && (dVar instanceof d0) && (eVar = ((d0) dVar).f233568a) != null && (eVar instanceof e0)) {
            Intent intent = new Intent();
            intent.putExtra("KSelectUserList", ((e0) eVar).f419586a.toByteArray());
            kVar.getActivity().setResult(-1, intent);
            kVar.getActivity().finish();
        }
        a0 a0Var = (a0) state.a(a0.class);
        if (a0Var != null && (fVarD3 = kVar.D3()) != null) {
            fVarD3.v(new d0(a0Var.f419579b));
        }
        return f0.f319900a;
    }
}
