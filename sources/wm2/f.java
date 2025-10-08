package wm2;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import vi2.g1;

/* loaded from: classes2.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar) {
        super(0);
        this.f393597d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f393597d;
        MMActivity activity = nVar.f393626d;
        kotlin.jvm.internal.o.g(activity, "activity");
        g1 g1Var = (g1) d05.z.f207384a.a(activity).a(g1.class);
        if (g1Var.F3() && !g1Var.D3()) {
            i1 i1Var = new i1((Context) nVar.f393626d, 1, true);
            i1Var.f198461i = new j(nVar);
            i1Var.f198469q = new k(nVar);
            i1Var.u();
        } else {
            io2.p pVar = nVar.f393629g;
            pVar.f271731e.invoke(Boolean.TRUE);
            pVar.f271736m = true;
            pVar.f271733g.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}
