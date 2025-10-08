package ux1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wk5.n0;

/* loaded from: classes9.dex */
public abstract class o {
    public static String E;
    public static String F;
    public static String G;
    public static int K;
    public static String L;
    public static String M;
    public static final HashMap N;
    public static boolean O;
    public static final ConcurrentHashMap P;
    public static final ConcurrentHashMap Q;

    /* renamed from: b */
    public static boolean f376759b;

    /* renamed from: c */
    public static boolean f376760c;

    /* renamed from: f */
    public static String f376763f;

    /* renamed from: g */
    public static int f376764g;

    /* renamed from: k */
    public static boolean f376768k;

    /* renamed from: n */
    public static long f376771n;

    /* renamed from: r */
    public static boolean f376775r;

    /* renamed from: x */
    public static float f376781x;

    /* renamed from: a */
    public static final i f376758a = new i(null);

    /* renamed from: d */
    public static final Map f376761d = new LinkedHashMap();

    /* renamed from: e */
    public static final Map f376762e = new LinkedHashMap();

    /* renamed from: h */
    public static String f376765h = "";

    /* renamed from: i */
    public static String f376766i = "";

    /* renamed from: j */
    public static String f376767j = "";

    /* renamed from: l */
    public static boolean f376769l = true;

    /* renamed from: m */
    public static String f376770m = "";

    /* renamed from: o */
    public static String f376772o = "";

    /* renamed from: p */
    public static int f376773p = 1001;

    /* renamed from: q */
    public static String f376774q = "";

    /* renamed from: s */
    public static String f376776s = "";

    /* renamed from: t */
    public static String f376777t = "";

    /* renamed from: u */
    public static String f376778u = "";

    /* renamed from: v */
    public static String f376779v = "";

    /* renamed from: w */
    public static String f376780w = "";

    /* renamed from: y */
    public static final List f376782y = new ArrayList();

    /* renamed from: z */
    public static final List f376783z = new ArrayList();
    public static final List A = new ArrayList();
    public static final List B = new ArrayList();
    public static final List C = new ArrayList();
    public static final List D = new ArrayList();
    public static final ArrayList H = ph5.c0.d("com.tencent.mm.plugin.finder.feed.ui.FinderNewUIB", "com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI", "com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI", "com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI", "com.tencent.mm.plugin.finder.ui.FinderShareFeedAffinityUI", "com.tencent.mm.plugin.finder.feed.ui.FinderTimelineLbsUI", "com.tencent.mm.plugin.finder.feed.ui.FinderLbsStreamListUI", "com.tencent.mm.plugin.finder.feed.ui.FinderMultiTaskUI", "com.tencent.mm.plugin.finder.feed.ui.FinderNewStyleTimelineUI", "com.tencent.mm.plugin.finder.feed.ui.FinderHorizontalVideoNewFormUI", "com.tencent.mm.plugin.finder.feed.ui.FinderHorizontalVideoHalfFeedUI", "com.tencent.mm.plugin.finder.ui.FinderImmersiveFeedUI", "com.tencent.mm.plugin.finder.feed.ui.BizProfileTimelineUI", "com.tencent.mm.plugin.finder.feed.ui.FinderSeeLaterDetailUI", "com.tencent.mm.plugin.finder.feed.ui.FinderLongFeedDetailUI");
    public static final ArrayList I = ph5.c0.d("com.tencent.mm.plugin.finder.feed.ui.FinderNewUIB", "com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI", "com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI", "com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI", "com.tencent.mm.plugin.finder.ui.FinderShareFeedAffinityUI", "com.tencent.mm.plugin.finder.feed.ui.FinderMultiTaskUI", "com.tencent.mm.plugin.finder.feed.ui.FinderNewStyleTimelineUI", "com.tencent.mm.plugin.finder.feed.ui.FinderHorizontalVideoNewFormUI", "com.tencent.mm.plugin.finder.feed.ui.FinderHorizontalVideoHalfFeedUI", "com.tencent.mm.plugin.finder.feed.ui.BizProfileTimelineUI", "com.tencent.mm.plugin.finder.feed.ui.FinderSeeLaterDetailUI", "com.tencent.mm.plugin.finder.feed.ui.FinderLongFeedDetailUI");

    /* renamed from: J */
    public static final ArrayList f376757J = ph5.c0.d("com.tencent.mm.plugin.finder.ui.fragment.FinderLbsTabFragment", "com.tencent.mm.plugin.finder.feed.ui.FinderNewUIC", "com.tencent.mm.plugin.finder.feed.ui.FinderTimelineLbsUI", "com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI", "com.tencent.mm.plugin.finder.search.FinderMixSearchUI", "com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI", "com.tencent.mm.plugin.finder.feed.ui.FinderFavFeedUI");

    static {
        l[] lVarArr = l.f376749d;
        K = 1;
        L = "";
        M = "";
        N = new HashMap();
        P = new ConcurrentHashMap();
        Q = new ConcurrentHashMap();
    }

    public static final boolean a(String str) {
        if (str == null) {
            return false;
        }
        if (n0.y(str, ".", false)) {
            if (!kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.fragment.FinderFriendTabFragment", str) && !kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.fragment.FinderFollowTabFragment", str) && !kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.fragment.FinderLbsTabFragment", str) && !kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.fragment.FinderMachineTabFragment", str) && !kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.fragment.FinderLbsSameCityTabFragment", str)) {
                return false;
            }
        } else if (!kotlin.jvm.internal.o.b("FinderFollowTabFragment", str) && !kotlin.jvm.internal.o.b("FinderFriendTabFragment", str) && !kotlin.jvm.internal.o.b("FinderLbsTabFragment", str) && !kotlin.jvm.internal.o.b("FinderMachineTabFragment", str) && !kotlin.jvm.internal.o.b("FinderLbsSameCityTabFragment", str)) {
            return false;
        }
        return true;
    }

    public static final void b(String str, Map map) {
        f376758a.e(str, map);
    }
}
