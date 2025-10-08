package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;

/* loaded from: classes2.dex */
public final class zl implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99406a;

    public zl(c75.s0 s0Var) {
        this.f99406a = s0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[5];
        fz fzVar = jz.f126821y1;
        c75.s0 s0Var = this.f99406a;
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
        Context context4 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        jz jzVarF4 = fzVar.f(context4);
        lVarArr[3] = new oh5.l("extra_info", jzVarF4 != null ? jzVarF4.f126848w : null);
        Context context5 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context5, "getContext(...)");
        jz jzVarF5 = fzVar.f(context5);
        lVarArr[4] = new oh5.l("enter_source_info", jzVarF5 != null ? jzVarF5.f126853y : null);
        return ph5.c1.j(lVarArr);
    }
}
