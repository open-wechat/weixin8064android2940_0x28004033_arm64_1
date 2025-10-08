package s72;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import wq4.bs0;
import wq4.jp1;
import wq4.sj1;

/* loaded from: classes2.dex */
public final class z7 extends u42.c {

    /* renamed from: e, reason: collision with root package name */
    public final String f353525e;

    /* renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.q2 f353526f;

    /* renamed from: g, reason: collision with root package name */
    public u72.m f353527g;

    /* renamed from: h, reason: collision with root package name */
    public bs0 f353528h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f353529i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f353530m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f353531n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f353532o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f353533p;

    /* renamed from: q, reason: collision with root package name */
    public final long f353534q;

    /* renamed from: r, reason: collision with root package name */
    public final long f353535r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f353536s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f353537t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f353538u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f353539v;

    /* renamed from: w, reason: collision with root package name */
    public Integer f353540w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353525e = "LiveSatisfactionQuestController";
        this.f353529i = oh5.h.a(d7.f352891d);
        this.f353530m = oh5.h.a(f7.f352960d);
        this.f353531n = oh5.h.a(c7.f352861d);
        this.f353532o = oh5.h.a(b7.f352833d);
        this.f353533p = oh5.h.a(e7.f352922d);
        this.f353534q = 3000L;
        this.f353535r = 10000L;
        this.f353537t = oh5.h.a(new k7(this));
        this.f353538u = oh5.h.a(new g7(this));
    }

    public static final String M3(z7 z7Var) {
        return (String) ((oh5.n) z7Var.f353538u).getValue();
    }

    public static final String N3(z7 z7Var) {
        return (String) ((oh5.n) z7Var.f353537t).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O3(s72.z7 r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.z7.O3(s72.z7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P3(s72.z7 r18, int r19, java.util.LinkedList r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.z7.P3(s72.z7, int, java.util.LinkedList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // u42.c
    public void D3() {
        FinderItem feedObject;
        jp1 liveInfo;
        sj1 sj1Var;
        FinderItem feedObject2;
        jp1 liveInfo2;
        sj1 sj1Var2;
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        int integer = 0;
        boolean z16 = (baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null || (liveInfo2 = feedObject2.getLiveInfo()) == null || (sj1Var2 = (sj1) liveInfo2.getCustom(71)) == null) ? false : sj1Var2.getBoolean(0);
        BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
        if (baseFinderFeed2 != null && (feedObject = baseFinderFeed2.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null && (sj1Var = (sj1) liveInfo.getCustom(71)) != null) {
            integer = sj1Var.getInteger(1);
        }
        long j16 = integer;
        com.tencent.mm.sdk.platformtools.m2.j(this.f353525e, "[checkAndShowSatisfaction] need:" + z16 + ", delay:" + j16 + ", hasShownSatisfaction:" + this.f353536s, null);
        if (z16 && !this.f353536s) {
            kotlinx.coroutines.q2 q2Var = this.f353526f;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            kotlinx.coroutines.x0 x0Var = gVar.f369888g;
            this.f353526f = x0Var != null ? kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new a7(this, j16, null), 2, null) : null;
        }
    }

    @Override // u42.c
    public void I3() {
        Integer num;
        c75.s0 s0Var;
        Context context;
        if (this.f353539v && (num = this.f353540w) != null && num.intValue() != 1 && (s0Var = this.f369882d.f369890i) != null && (context = s0Var.f20431e) != null) {
            R3(context, "onUnFocusFeedCenter", false, null);
        }
        this.f353539v = false;
        this.f353540w = null;
        kotlinx.coroutines.q2 q2Var = this.f353526f;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    public final int Q3() {
        return ((Number) ((oh5.n) this.f353532o).getValue()).intValue();
    }

    public final void R3(Context context, String str, boolean z16, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f353525e, "[notifyRemoveFeed] scene:" + str, null);
        ah0.v.V(new n7(str2, context, this, z16));
    }
}
