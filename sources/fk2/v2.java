package fk2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.HashMap;
import wq4.al2;

/* loaded from: classes2.dex */
public final class v2 {

    /* renamed from: a, reason: collision with root package name */
    public static final v2 f230667a = new v2();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f230668b = oh5.h.a(u2.f230659d);

    /* renamed from: c, reason: collision with root package name */
    public static r2 f230669c;

    public final void a(int i16, al2 al2Var, sf2.j5 j5Var, int i17) {
        s2 s2VarC = c(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RefreshReporter", "tab_" + i16 + ",tab\u5237\u65b0\u6587\u6848\u70b9\u51fb\uff08\u5237\u65b0\u6b21\u6570\uff1a" + s2VarC.f230622c + "\uff09,playPercent=" + i17 + ',' + b(j5Var), null);
        if (s2VarC.f230622c == 0) {
            s2VarC.a(i16);
        }
        d(al2Var, j5Var, i17, s2VarC.f230622c, t2.f230638g);
        s2VarC.f230620a = false;
        s2VarC.f230621b = null;
        s2VarC.a(i16);
        f230669c = null;
    }

    public final String b(sf2.j5 j5Var) {
        if (!(j5Var instanceof BaseFinderFeed)) {
            return "NULL";
        }
        StringBuilder sb6 = new StringBuilder("id:");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
        sb6.append(ah0.v.t(baseFinderFeed.getFeedObject().getId()));
        sb6.append(" nick:");
        sb6.append(baseFinderFeed.getFeedObject().getNickName());
        return sb6.toString();
    }

    public final s2 c(int i16) {
        oh5.g gVar = f230668b;
        s2 s2Var = (s2) ((HashMap) ((oh5.n) gVar).getValue()).get(Integer.valueOf(i16));
        if (s2Var != null) {
            return s2Var;
        }
        s2 s2Var2 = new s2(false, null, 0, 7, null);
        ((HashMap) ((oh5.n) gVar).getValue()).put(Integer.valueOf(i16), s2Var2);
        return s2Var2;
    }

    public final void d(al2 al2Var, sf2.j5 j5Var, int i16, int i17, t2 t2Var) {
        oh5.f0 f0Var;
        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
        if (al2Var == null || baseFinderFeed == null) {
            f0Var = null;
        } else {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("finder_timeline_top_refresh", null, ph5.c1.j(new oh5.l("finder_tab_context_id", al2Var.getString(2)), new oh5.l("finder_context_id", al2Var.getString(1)), new oh5.l("comment_scene", Integer.valueOf(al2Var.getInteger(5))), new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId())), new oh5.l("session_buffer", baseFinderFeed.c0()), new oh5.l("timeline_top_refresh_type", Integer.valueOf(t2Var.f230640d)), new oh5.l("top_refresh_max_playpercent", Integer.valueOf(i16)), new oh5.l("top_refresh_count", Integer.valueOf(i17))), 1, false);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RefreshReporter", "finder_timeline_top_refresh report fail,reporterContext=" + al2Var + ",curFeed=" + j5Var, null);
        }
    }
}
