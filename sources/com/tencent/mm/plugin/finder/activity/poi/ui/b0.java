package com.tencent.mm.plugin.finder.activity.poi.ui;

import java.util.Map;
import ph5.c1;

/* loaded from: classes10.dex */
public final class b0 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ FinderPoiLbsListUI f96136a;

    public b0(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96136a = finderPoiLbsListUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        int i16 = FinderPoiLbsListUI.V;
        FinderPoiLbsListUI finderPoiLbsListUI = this.f96136a;
        return c1.j(new oh5.l("poi_search_type", Integer.valueOf(finderPoiLbsListUI.U6() ? 1 : 0)), new oh5.l("finder_post_sessionid", FinderPoiLbsListUI.T6(finderPoiLbsListUI)), new oh5.l("has_trigger_next_page", Integer.valueOf(finderPoiLbsListUI.K ? 1 : 0)));
    }
}
