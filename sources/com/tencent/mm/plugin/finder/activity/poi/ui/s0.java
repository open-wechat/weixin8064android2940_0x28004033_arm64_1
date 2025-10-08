package com.tencent.mm.plugin.finder.activity.poi.ui;

import java.util.Map;
import ph5.b1;

/* loaded from: classes10.dex */
public final class s0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96188a;

    public s0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96188a = finderPoiNormalLbsListUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        return b1.d(new oh5.l("finder_post_sessionid", FinderPoiNormalLbsListUI.T6(this.f96188a)));
    }
}
