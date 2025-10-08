package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class tf implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ al2 f127921a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderItem f127922b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderItem f127923c;

    public tf(al2 al2Var, FinderItem finderItem, FinderItem finderItem2) {
        this.f127921a = al2Var;
        this.f127922b = finderItem;
        this.f127923c = finderItem2;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[5];
        al2 al2Var = this.f127921a;
        lVarArr[0] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[1] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[2] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(this.f127922b.getId()));
        lVarArr[4] = new oh5.l("template_follow_object_id", ah0.v.t(this.f127923c.getId()));
        return ph5.c1.j(lVarArr);
    }
}
