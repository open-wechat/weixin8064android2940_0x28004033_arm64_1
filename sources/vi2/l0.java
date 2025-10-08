package vi2;

import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;

/* loaded from: classes.dex */
public final class l0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f382299a;

    public l0(u0 u0Var) {
        this.f382299a = u0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[4];
        fz fzVar = jz.f126821y1;
        u0 u0Var = this.f382299a;
        jz jzVarF = fzVar.f(u0Var.getActivity());
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
        jz jzVarF2 = fzVar.f(u0Var.getActivity());
        lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        jz jzVarF3 = fzVar.f(u0Var.getActivity());
        lVarArr[2] = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
        jz jzVarF4 = fzVar.f(u0Var.getActivity());
        lVarArr[3] = new oh5.l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
        return ph5.c1.j(lVarArr);
    }
}
