package ax4;

import android.view.View;
import com.tencent.mm.R;
import di5.l;
import hl.i1;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.n;
import x25.f0;
import x25.l0;
import x25.r0;
import x25.s0;
import x25.u0;

/* loaded from: classes.dex */
public final class c extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ f f10279d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar) {
        super(1);
        this.f10279d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.e eVar;
        l0 state = (l0) obj;
        o.g(state, "state");
        f0 f0Var = (f0) state.a(f0.class);
        f fVar = this.f10279d;
        if (f0Var != null) {
            ((i1) ((n) fVar.f10282d).getValue()).b().setVisibility(0);
            View viewFindViewById = ((i1) ((n) fVar.f10282d).getValue()).b().findViewById(R.id.k12);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(R.drawable.ahm);
            }
        }
        r0 r0Var = (r0) state.a(r0.class);
        if (r0Var != null && (eVar = r0Var.f233568a) != null && (eVar instanceof u0)) {
            if (((u0) eVar).f419649b == s0.f419636d) {
                s25.j jVar = r0Var.f419632b;
                jVar.getClass();
                if (jVar.f351532h.d(jVar)) {
                    ((i1) ((n) fVar.f10282d).getValue()).b().c();
                    ((i1) ((n) fVar.f10282d).getValue()).b().clearFocus();
                    fVar.E3();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
