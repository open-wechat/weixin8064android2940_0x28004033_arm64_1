package com.tencent.mm.plugin.finder.activity.poi.ui;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiLbsListUI$buildItemCoverts$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderPoiLbsListUI$buildItemCoverts$1 implements c75.s {
    final /* synthetic */ FinderPoiLbsListUI this$0;

    public FinderPoiLbsListUI$buildItemCoverts$1(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.this$0 = finderPoiLbsListUI;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        return type != 2 ? type != 4 ? new k22.l() : new k22.m() : new k22.b0(this.this$0.S);
    }
}
