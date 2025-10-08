package com.tencent.mm.plugin.finder.convert;

import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class y implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ al2 f99282a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.c0 f99283b;

    public y(al2 al2Var, sf2.c0 c0Var) {
        this.f99282a = al2Var;
        this.f99283b = c0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[4];
        al2 al2Var = this.f99282a;
        lVarArr[0] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[1] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[2] = new oh5.l("collection_id", ah0.v.t(this.f99283b.getItemId()));
        lVarArr[3] = new oh5.l("sub_tab_type", 2);
        return ph5.c1.j(lVarArr);
    }
}
