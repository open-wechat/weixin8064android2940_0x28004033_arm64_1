package com.tencent.mm.plugin.finder.activity.poi.ui;

import java.util.Map;
import ph5.c1;

/* loaded from: classes10.dex */
public final class q0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96184a;

    public q0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96184a = finderPoiNormalLbsListUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        int i16 = FinderPoiNormalLbsListUI.P;
        FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = this.f96184a;
        return c1.j(new oh5.l("poi_search_type", Integer.valueOf(finderPoiNormalLbsListUI.X6() ? 1 : 0)), new oh5.l("finder_post_sessionid", FinderPoiNormalLbsListUI.T6(finderPoiNormalLbsListUI)), new oh5.l("has_trigger_next_page", Integer.valueOf(finderPoiNormalLbsListUI.E ? 1 : 0)));
    }
}
