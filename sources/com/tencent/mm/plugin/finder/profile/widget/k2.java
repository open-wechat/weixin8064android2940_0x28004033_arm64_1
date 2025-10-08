package com.tencent.mm.plugin.finder.profile.widget;

import java.util.Map;

/* loaded from: classes2.dex */
public final class k2 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f117748a;

    public k2(o2 o2Var) {
        this.f117748a = o2Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        o2 o2Var = this.f117748a;
        return ph5.c1.j(new oh5.l("finder_context_id", o2Var.f117789b.getString(1)), new oh5.l("finder_tab_context_id", o2Var.f117789b.getString(2)), new oh5.l("comment_scene", Integer.valueOf(o2Var.f117789b.getInteger(5))), new oh5.l("author_finder_username", np2.c.e(o2Var.f117788a)));
    }
}
