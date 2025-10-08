package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class a3 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ug2.c0 f114650a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114651b;

    public a3(ug2.c0 c0Var, c75.s0 s0Var) {
        this.f114650a = c0Var;
        this.f114651b = s0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        rv1 rv1Var = (rv1) this.f114650a.f372835d.getCustom(0);
        int i16 = rv1Var != null ? rv1Var.getInteger(1) == 0 ? 0 : 1 : -1;
        oh5.l[] lVarArr = new oh5.l[4];
        fz fzVar = jz.f126821y1;
        c75.s0 s0Var = this.f114651b;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVarF = fzVar.f(context);
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVarF2 = fzVar.f(context2);
        lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        jz jzVarF3 = fzVar.f(context3);
        lVarArr[2] = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
        lVarArr[3] = new oh5.l("live_square_notice_action_type", Integer.valueOf(i16));
        return ph5.c1.j(lVarArr);
    }
}
