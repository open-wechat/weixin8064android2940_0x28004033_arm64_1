package tx1;

import android.app.Activity;

/* loaded from: classes14.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f367916a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static l0 f367917b;

    /* renamed from: c, reason: collision with root package name */
    public static h f367918c;

    /* renamed from: d, reason: collision with root package name */
    public static o0 f367919d;

    /* renamed from: e, reason: collision with root package name */
    public static z f367920e;

    /* renamed from: f, reason: collision with root package name */
    public static f0 f367921f;

    /* renamed from: g, reason: collision with root package name */
    public static i0 f367922g;

    /* renamed from: h, reason: collision with root package name */
    public static n f367923h;

    /* renamed from: i, reason: collision with root package name */
    public static k f367924i;

    /* renamed from: j, reason: collision with root package name */
    public static w f367925j;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(int i16, String pageName) {
        kotlin.jvm.internal.o.g(pageName, "pageName");
        switch (pageName.hashCode()) {
            case -2031553009:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI")) {
                    b(i16, f367919d);
                    if (i16 == 2) {
                        f367919d = null;
                        break;
                    }
                }
                break;
            case -1615773847:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI")) {
                    b(i16, f367921f);
                    if (i16 == 2) {
                        f367921f = null;
                        break;
                    }
                }
                break;
            case -1605333887:
                if (pageName.equals("com.tencent.mm.plugin.finder.search.FinderFeedSearchUI")) {
                    b(i16, f367922g);
                    if (i16 == 2) {
                        f367922g = null;
                        break;
                    }
                }
                break;
            case -1490149623:
                if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI")) {
                    b(i16, f367918c);
                    if (i16 == 2) {
                        f367918c = null;
                        break;
                    }
                }
                break;
            case -936307702:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI")) {
                    b(i16, f367925j);
                    if (i16 == 2) {
                        f367925j = null;
                        break;
                    }
                }
                break;
            case 1670085563:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderFavTimelineUI")) {
                    b(i16, f367924i);
                    if (i16 == 2) {
                        f367924i = null;
                        break;
                    }
                }
                break;
            case 1670607163:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderFeedRelTimelineUI")) {
                    b(i16, f367923h);
                    if (i16 == 2) {
                        f367923h = null;
                        break;
                    }
                }
                break;
            case 1878606788:
                if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderLikedFeedUI")) {
                    b(i16, f367920e);
                    if (i16 == 2) {
                        f367920e = null;
                        break;
                    }
                }
                break;
            case 1966129866:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderTimelineUI")) {
                    b(i16, f367917b);
                    if (i16 == 2) {
                        f367917b = null;
                        break;
                    }
                }
                break;
            case 2029821223:
                if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI")) {
                    b(i16, f367918c);
                    if (i16 == 2) {
                        f367918c = null;
                        break;
                    }
                }
                break;
        }
    }

    public final void b(int i16, p0 p0Var) {
        if (i16 == 0) {
            if (p0Var != null) {
                p0Var.c();
            }
        } else if (i16 == 1) {
            if (p0Var != null) {
                p0Var.d();
            }
        } else if (i16 == 2) {
            if (p0Var != null) {
                p0Var.b();
            }
        } else if (i16 == 3 && p0Var != null) {
            p0Var.a();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c(String pageName, Activity activity) {
        o0 o0Var;
        f0 f0Var;
        i0 i0Var;
        h hVar;
        w wVar;
        k kVar;
        n nVar;
        z zVar;
        l0 l0Var;
        h hVar2;
        kotlin.jvm.internal.o.g(pageName, "pageName");
        switch (pageName.hashCode()) {
            case -2031553009:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI") && (o0Var = f367919d) != null) {
                    o0Var.e(3, "com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI", activity);
                    break;
                }
                break;
            case -1615773847:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI") && (f0Var = f367921f) != null) {
                    f0Var.e(3, "com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI", activity);
                    break;
                }
                break;
            case -1605333887:
                if (pageName.equals("com.tencent.mm.plugin.finder.search.FinderFeedSearchUI") && (i0Var = f367922g) != null) {
                    i0Var.e(3, "com.tencent.mm.plugin.finder.search.FinderFeedSearchUI", activity);
                    break;
                }
                break;
            case -1490149623:
                if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI") && (hVar = f367918c) != null) {
                    hVar.e(3, "com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI", activity);
                    break;
                }
                break;
            case -936307702:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI") && (wVar = f367925j) != null) {
                    wVar.e(3, "com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI", activity);
                    break;
                }
                break;
            case 1670085563:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderFavTimelineUI") && (kVar = f367924i) != null) {
                    kVar.e(3, "com.tencent.mm.plugin.finder.feed.ui.FinderFavTimelineUI", activity);
                    break;
                }
                break;
            case 1670607163:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderFeedRelTimelineUI") && (nVar = f367923h) != null) {
                    nVar.e(3, "com.tencent.mm.plugin.finder.search.FinderFeedSearchUI", activity);
                    break;
                }
                break;
            case 1878606788:
                if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderLikedFeedUI") && (zVar = f367920e) != null) {
                    zVar.e(3, "com.tencent.mm.plugin.finder.ui.FinderLikedFeedUI", activity);
                    break;
                }
                break;
            case 1966129866:
                if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderTimelineUI") && (l0Var = f367917b) != null) {
                    l0Var.e(3, pageName, activity);
                    break;
                }
                break;
            case 2029821223:
                if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI") && (hVar2 = f367918c) != null) {
                    hVar2.e(3, "com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI", activity);
                    break;
                }
                break;
        }
    }
}
