package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;

/* loaded from: classes2.dex */
public final class mn implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98347a;

    public mn(c75.s0 s0Var) {
        this.f98347a = s0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[3];
        d05.u uVar = d05.u.f207372a;
        c75.s0 s0Var = this.f98347a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String str2 = ((jz) uVar.b(context).a(jz.class)).f126836q;
        if (str2 == null) {
            str2 = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", str2);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        String str3 = ((jz) uVar.b(context2).a(jz.class)).f126832o;
        lVarArr[1] = new oh5.l("finder_context_id", str3 != null ? str3 : "");
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(((jz) uVar.b(context3).a(jz.class)).f126830m));
        return ph5.c1.j(lVarArr);
    }
}
