package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.finder.storage.s20;

/* loaded from: classes6.dex */
public final class ya {

    /* renamed from: a */
    public static final ya f100253a = new ya();

    public final long a() {
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_CURRENT_FAST_ENTER_LEVEL_INT_SYNC, 0);
        if (iR == 1) {
            return (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderNewFeedTipsFastEnterFirstTimeInterval", 86400) * 1000) / o();
        }
        if (iR == 2) {
            return (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderNewFeedTipsFastEnterSecondTimeInterval", 172800) * 1000) / o();
        }
        if (iR != 3) {
            return 0L;
        }
        return (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderNewFeedTipsFastEnterThirdTimeInterval", 604800) * 1000) / o();
    }

    public final long b() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_square_red_dot_interval, 7200) * 1000) / o()) + a();
    }

    public final long c() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_ultron_discovery_live_on_finder_reddot_tips_interval, 300) * 1000) / o()) + a();
    }

    public final long d() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_more_tab_follow_entrance_red_dot_interval, 7200) * 1000) / o()) + a();
    }

    public final long e() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_more_tab_follow_tab_red_dot_interval, 0) * 1000) / o()) + a();
    }

    public final long f() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_more_tab_friend_tab_red_dot_interval, 7200) * 1000) / o()) + a();
    }

    public final long g() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_more_tab_friend_post_tab_red_dot_interval, 7200) * 1000) / o()) + a();
    }

    public final long h() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_more_tab_hot_tab_red_dot_interval, 7200) * 1000) / o()) + a();
    }

    public final long i() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_more_tab_live_tab_red_dot_interval, 7200) * 1000) / o()) + a();
    }

    public final long j() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_more_tab_nearby_red_dot_interval, 7200) * 1000) / o()) + a();
    }

    public final long k() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_more_tab_news_tab_red_dot_interval, 7200) * 1000) / o()) + a();
    }

    public final long l() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_new_msg_tips_enter_interval, 7200) * 1000) / o()) + a();
    }

    public final long m() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_ultron_discovery_share_finder_reddot_tips_interval, 300) * 1000) / o()) + a();
    }

    public final long n() {
        return ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_ultron_discovery_social_hot_spot_reddot_tips_interval, 300) * 1000) / o()) + a();
    }

    public final int o() {
        boolean z16;
        boolean z17;
        int iIntValue;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (!z17) {
            return 1;
        }
        if (oc0.f120146a.D()) {
            g20 g20Var = g20.f119691a;
            a20 a20Var = a20.f118939a;
            s20 s20Var = new s20("USERINFO_FINDER_TEST_RED_DOT_FACTOR_INT_SYNC", ph5.c0.i(1, 1000000000), ph5.c0.i("\u9ed8\u8ba4", "\u65e0\u9650\u5236"));
            s20Var.f120375e = "\u5e38\u7528";
            iIntValue = ((Number) g20Var.d(a20Var, "\u7ea2\u70b9\u662f\u5426\u9650\u9891", 1, s20Var)).intValue();
        } else {
            iIntValue = ((Number) ((o32.g) ((oh5.n) oc0.f120162m).getValue()).p()).intValue();
        }
        return iIntValue;
    }
}
