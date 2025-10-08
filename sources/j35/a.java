package j35;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import x25.r0;
import x25.s0;
import x25.u0;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c f276522d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(1);
        this.f276522d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.e eVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.f0 f0Var = (x25.f0) state.a(x25.f0.class);
        c cVar = this.f276522d;
        if (f0Var != null) {
            m2.j("MicroMsg.SelectContactBaseMvvmListUIC", "InitAction", null);
            cVar.J3().b().setVisibility(0);
            cVar.J3().b().setDefaultHint(cVar.getString(R.string.b05));
            View viewFindViewById = cVar.J3().b().findViewById(R.id.m7g);
            if (viewFindViewById != null) {
                viewFindViewById.setBackground(null);
            }
            View viewFindViewById2 = cVar.J3().b().findViewById(R.id.k12);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundResource(R.drawable.ahm);
            }
        }
        r0 r0Var = (r0) state.a(r0.class);
        if (r0Var != null && (eVar = r0Var.f233568a) != null && (eVar instanceof u0)) {
            if (((u0) eVar).f419649b == s0.f419636d) {
                s25.j jVar = r0Var.f419632b;
                jVar.getClass();
                if (jVar.f351532h.d(jVar)) {
                    cVar.J3().b().c();
                    cVar.J3().b().clearFocus();
                    cVar.E3();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
