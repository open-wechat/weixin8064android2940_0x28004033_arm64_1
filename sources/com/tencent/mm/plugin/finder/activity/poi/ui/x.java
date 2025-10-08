package com.tencent.mm.plugin.finder.activity.poi.ui;

import java.util.Map;
import ph5.c1;
import wq4.u71;

/* loaded from: classes10.dex */
public final class x implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ FinderPoiLbsListUI f96196a;

    public x(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96196a = finderPoiLbsListUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[3];
        FinderPoiLbsListUI finderPoiLbsListUI = this.f96196a;
        u71 u71Var = finderPoiLbsListUI.L;
        lVarArr[0] = new oh5.l("poiid", u71Var != null ? u71Var.getString(4) : null);
        lVarArr[1] = new oh5.l("finder_post_sessionid", FinderPoiLbsListUI.T6(finderPoiLbsListUI));
        lVarArr[2] = new oh5.l("poi_search_type", Integer.valueOf(finderPoiLbsListUI.U6() ? 1 : 0));
        return c1.j(lVarArr);
    }
}
