package f74;

import java.util.Map;

/* loaded from: classes9.dex */
public final class z3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f227132d;

    public z3(Map map) {
        this.f227132d = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer numValueOf = Integer.valueOf(y84.a.f432916a.a("ting_listen_main_page_init_tab_type", false) ? 2 : 1);
        Map map = this.f227132d;
        map.put("jump_page", numValueOf);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("tyt_discover_enter", "view_clk", this.f227132d, 5, false);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("tyt_discover_enter", "view_clk", map, 31087);
    }
}
