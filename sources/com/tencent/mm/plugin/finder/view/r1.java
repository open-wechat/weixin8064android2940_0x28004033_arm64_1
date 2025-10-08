package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;

/* loaded from: classes3.dex */
public final class r1 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ z1 f124896a;

    /* renamed from: b */
    public final /* synthetic */ String f124897b;

    public r1(z1 z1Var, String str) {
        this.f124896a = z1Var;
        this.f124897b = str;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[8];
        z1 z1Var = this.f124896a;
        lVarArr[0] = new oh5.l("comment_id", ah0.v.t(z1Var.f125402e));
        lVarArr[1] = new oh5.l("report_extra_data", this.f124897b);
        lVarArr[2] = new oh5.l("unexpose_reason", Integer.valueOf(kotlin.jvm.internal.o.b(str, "view_unexp") ? z1Var.f125406i : 0));
        lVarArr[3] = new oh5.l("close_ad_comment_reason", wk5.i0.r(ph5.n0.e0(z1Var.f125410m, null, null, null, 0, null, q1.f124815d, 31, null), ",", ";", false));
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(z1Var.f125400c);
        lVarArr[4] = new oh5.l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
        jz jzVarF2 = fzVar.f(z1Var.f125400c);
        lVarArr[5] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        jz jzVarF3 = fzVar.f(z1Var.f125400c);
        lVarArr[6] = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
        jz jzVarF4 = fzVar.f(z1Var.f125400c);
        lVarArr[7] = new oh5.l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
        return ph5.c1.j(lVarArr);
    }
}
