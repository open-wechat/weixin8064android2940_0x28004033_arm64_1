package com.tencent.mm.plugin.finder.feed.model.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class m0 {
    public static final m0 A;
    public static final m0 B;
    public static final m0 C;
    public static final /* synthetic */ m0[] D;

    /* renamed from: e, reason: collision with root package name */
    public static final l0 f102154e;

    /* renamed from: f, reason: collision with root package name */
    public static final m0 f102155f;

    /* renamed from: g, reason: collision with root package name */
    public static final m0 f102156g;

    /* renamed from: h, reason: collision with root package name */
    public static final m0 f102157h;

    /* renamed from: i, reason: collision with root package name */
    public static final m0 f102158i;

    /* renamed from: m, reason: collision with root package name */
    public static final m0 f102159m;

    /* renamed from: n, reason: collision with root package name */
    public static final m0 f102160n;

    /* renamed from: o, reason: collision with root package name */
    public static final m0 f102161o;

    /* renamed from: p, reason: collision with root package name */
    public static final m0 f102162p;

    /* renamed from: q, reason: collision with root package name */
    public static final m0 f102163q;

    /* renamed from: r, reason: collision with root package name */
    public static final m0 f102164r;

    /* renamed from: s, reason: collision with root package name */
    public static final m0 f102165s;

    /* renamed from: t, reason: collision with root package name */
    public static final m0 f102166t;

    /* renamed from: u, reason: collision with root package name */
    public static final m0 f102167u;

    /* renamed from: v, reason: collision with root package name */
    public static final m0 f102168v;

    /* renamed from: w, reason: collision with root package name */
    public static final m0 f102169w;

    /* renamed from: x, reason: collision with root package name */
    public static final m0 f102170x;

    /* renamed from: y, reason: collision with root package name */
    public static final m0 f102171y;

    /* renamed from: z, reason: collision with root package name */
    public static final m0 f102172z;

    /* renamed from: d, reason: collision with root package name */
    public final int f102173d;

    static {
        m0 m0Var = new m0("FEED_DEFAULT", 0, -1);
        f102155f = m0Var;
        m0 m0Var2 = new m0("FEED_TIMELINE_ALL", 1, 0);
        f102156g = m0Var2;
        m0 m0Var3 = new m0("FEED_TIMELINE_FRIEND", 2, 1);
        f102157h = m0Var3;
        m0 m0Var4 = new m0("FEED_TIMELINE_LBS", 3, 2);
        f102158i = m0Var4;
        m0 m0Var5 = new m0("FEED_TIMELINE_LBS_SAMECITY", 4, 35);
        f102159m = m0Var5;
        m0 m0Var6 = new m0("FEED_NEARBY_LIVE", 5, 1001);
        f102160n = m0Var6;
        m0 m0Var7 = new m0("FEED_TIMELINE_FOLLOW", 6, 3);
        f102161o = m0Var7;
        m0 m0Var8 = new m0("FEED_TIMELINE_MACHINE", 7, 4);
        f102162p = m0Var8;
        m0 m0Var9 = new m0("FEED_PROFILE", 8, 100);
        f102163q = m0Var9;
        m0 m0Var10 = new m0("FEED_PROFILE_TIMELINE", 9, 101);
        f102164r = m0Var10;
        m0 m0Var11 = new m0("FEED_LIKED_TIMELINE", 10, 102);
        f102165s = m0Var11;
        m0 m0Var12 = new m0("FEED_RETRANSMIT_SOURCE", 11, 103);
        f102166t = m0Var12;
        m0 m0Var13 = new m0("FEED_TOPIC_TIMELINE", 12, 104);
        f102167u = m0Var13;
        m0 m0Var14 = new m0("FEED_FAV_LIST", 13, 105);
        f102168v = m0Var14;
        m0 m0Var15 = new m0("FEED_FOLDED_LIST", 14, 106);
        f102169w = m0Var15;
        m0 m0Var16 = new m0("FEED_FRIEND_LIKE_LIST", 15, 107);
        f102170x = m0Var16;
        m0 m0Var17 = new m0("SELF_FEED_PROFILE", 16, 108);
        f102171y = m0Var17;
        m0 m0Var18 = new m0("SELF_FEED_FULL_PROFILE", 17, 109);
        f102172z = m0Var18;
        m0 m0Var19 = new m0("SELF_FEED_AT_MANAGER", 18, 200);
        A = m0Var19;
        m0 m0Var20 = new m0("FEED_REL_RECOMMEND", 19, 17);
        B = m0Var20;
        m0 m0Var21 = new m0("FEED_AT_TIMELINE", 20, 18);
        C = m0Var21;
        m0[] m0VarArr = {m0Var, m0Var2, m0Var3, m0Var4, m0Var5, m0Var6, m0Var7, m0Var8, m0Var9, m0Var10, m0Var11, m0Var12, m0Var13, m0Var14, m0Var15, m0Var16, m0Var17, m0Var18, m0Var19, m0Var20, m0Var21};
        D = m0VarArr;
        wh5.b.a(m0VarArr);
        f102154e = new l0(null);
    }

    public m0(String str, int i16, int i17) {
        this.f102173d = i17;
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) D.clone();
    }
}
