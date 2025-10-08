package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.Map;
import wq4.al2;
import wq4.tq2;

/* loaded from: classes2.dex */
public final class pf implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ al2 f127389a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderItem f127390b;

    public pf(al2 al2Var, FinderItem finderItem) {
        this.f127389a = al2Var;
        this.f127390b = finderItem;
    }

    @Override // tq1.a
    public final Map b(String str) {
        tq2 tmpl_info;
        tq2 tmpl_info2;
        oh5.l[] lVarArr = new oh5.l[6];
        String string = null;
        al2 al2Var = this.f127389a;
        lVarArr[0] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[1] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[2] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        FinderItem finderItem = this.f127390b;
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(finderItem.getId()));
        FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
        lVarArr[4] = new oh5.l("template_type", (objectDesc == null || (tmpl_info2 = objectDesc.getTmpl_info()) == null) ? null : Integer.valueOf(tmpl_info2.getInteger(1)));
        FinderObjectDesc objectDesc2 = finderItem.getFeedObject().getObjectDesc();
        if (objectDesc2 != null && (tmpl_info = objectDesc2.getTmpl_info()) != null) {
            string = tmpl_info.getString(0);
        }
        lVarArr[5] = new oh5.l("templateid", string);
        return ph5.c1.j(lVarArr);
    }
}
