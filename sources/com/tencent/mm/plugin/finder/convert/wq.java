package com.tencent.mm.plugin.finder.convert;

import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class wq implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ al2 f99199a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gf5.m4 f99200b;

    public wq(al2 al2Var, gf5.m4 m4Var) {
        this.f99199a = al2Var;
        this.f99200b = m4Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        String string2;
        oh5.l[] lVarArr = new oh5.l[4];
        String str2 = "";
        al2 al2Var = this.f99199a;
        if (al2Var == null || (string = al2Var.getString(2)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", string);
        if (al2Var != null && (string2 = al2Var.getString(1)) != null) {
            str2 = string2;
        }
        lVarArr[1] = new oh5.l("finder_context_id", str2);
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0));
        lVarArr[3] = new oh5.l("productid", Long.valueOf(this.f99200b.f242183d));
        return ph5.c1.j(lVarArr);
    }
}
