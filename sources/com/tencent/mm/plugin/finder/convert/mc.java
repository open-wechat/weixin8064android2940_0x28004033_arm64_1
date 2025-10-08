package com.tencent.mm.plugin.finder.convert;

import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class mc implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ al2 f98328a;

    public mc(al2 al2Var) {
        this.f98328a = al2Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[4];
        al2 al2Var = this.f98328a;
        lVarArr[0] = new oh5.l("behaviour_session_id", al2Var != null ? al2Var.getString(0) : null);
        lVarArr[1] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[2] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[3] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        return ph5.c1.j(lVarArr);
    }
}
