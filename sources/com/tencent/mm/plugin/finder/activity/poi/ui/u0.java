package com.tencent.mm.plugin.finder.activity.poi.ui;

import java.util.Map;
import ph5.c1;
import wq4.u71;

/* loaded from: classes10.dex */
public final class u0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96192a;

    public u0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96192a = finderPoiNormalLbsListUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[3];
        FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = this.f96192a;
        u71 u71Var = finderPoiNormalLbsListUI.F;
        lVarArr[0] = new oh5.l("poiid", u71Var != null ? u71Var.getString(4) : null);
        lVarArr[1] = new oh5.l("finder_post_sessionid", FinderPoiNormalLbsListUI.T6(finderPoiNormalLbsListUI));
        lVarArr[2] = new oh5.l("poi_search_type", Integer.valueOf(finderPoiNormalLbsListUI.X6() ? 1 : 0));
        return c1.j(lVarArr);
    }
}
