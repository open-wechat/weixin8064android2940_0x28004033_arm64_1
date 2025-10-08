package com.tencent.mm.plugin.finder.feed.jumper;

import ah0.v;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;
import java.util.Map;
import kotlin.Metadata;
import kq1.a;
import oh5.l;
import ph5.c1;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/jumper/FinderWeAppHalfScreenHTListener;", "Lcom/tencent/mm/plugin/appbrand/config/WeAppHalfScreenHeaderTipsListener;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderWeAppHalfScreenHTListener extends WeAppHalfScreenHeaderTipsListener {

    /* renamed from: e, reason: collision with root package name */
    public final Long f101285e;

    /* renamed from: f, reason: collision with root package name */
    public final String f101286f;

    /* renamed from: g, reason: collision with root package name */
    public final String f101287g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f101288h;

    /* renamed from: i, reason: collision with root package name */
    public final int f101289i;

    /* renamed from: m, reason: collision with root package name */
    public String f101290m = "";

    public FinderWeAppHalfScreenHTListener(Long l16, String str, String str2, Integer num, int i16) {
        this.f101285e = l16;
        this.f101286f = str;
        this.f101287g = str2;
        this.f101288h = num;
        this.f101289i = i16;
    }

    public static void e(FinderWeAppHalfScreenHTListener finderWeAppHalfScreenHTListener, String str, String str2, Map map, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            map = null;
        }
        l[] lVarArr = new l[5];
        Long l16 = finderWeAppHalfScreenHTListener.f101285e;
        lVarArr[0] = new l("feed_id", v.t(l16 != null ? l16.longValue() : 0L));
        lVarArr[1] = new l("trigger_source_type", Integer.valueOf(finderWeAppHalfScreenHTListener.f101289i));
        lVarArr[2] = new l("finder_context_id", finderWeAppHalfScreenHTListener.f101286f);
        lVarArr[3] = new l("finder_tab_context_id", finderWeAppHalfScreenHTListener.f101287g);
        lVarArr[4] = new l("comment_scene", finderWeAppHalfScreenHTListener.f101288h);
        Map mapJ = c1.j(lVarArr);
        if (map != null) {
            mapJ = c1.l(mapJ, map);
        }
        ((a) ((lq1.v) n0.c(lq1.v.class))).yc(str, str2, mapJ, 25496);
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener
    public void c() {
        e(this, this.f101290m, "view_clk", null, 4, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener
    public void d() {
        e(this, this.f101290m, "view_exp", null, 4, null);
    }
}
