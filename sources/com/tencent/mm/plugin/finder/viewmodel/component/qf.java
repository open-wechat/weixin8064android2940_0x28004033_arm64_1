package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class qf implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ al2 f127511a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderItem f127512b;

    public qf(al2 al2Var, FinderItem finderItem) {
        this.f127511a = al2Var;
        this.f127512b = finderItem;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[4];
        al2 al2Var = this.f127511a;
        lVarArr[0] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[1] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[2] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(this.f127512b.getId()));
        return ph5.c1.j(lVarArr);
    }
}
