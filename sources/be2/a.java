package be2;

import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f14700d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f14701e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f14702f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f14703g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f14704h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f14705i;

    /* renamed from: m, reason: collision with root package name */
    public static final a f14706m;

    /* renamed from: n, reason: collision with root package name */
    public static final a f14707n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f14708o;

    /* renamed from: p, reason: collision with root package name */
    public static final a f14709p;

    /* renamed from: q, reason: collision with root package name */
    public static final a f14710q;

    /* renamed from: r, reason: collision with root package name */
    public static final a f14711r;

    /* renamed from: s, reason: collision with root package name */
    public static final a f14712s;

    /* renamed from: t, reason: collision with root package name */
    public static final a f14713t;

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ a[] f14714u;

    static {
        a aVar = new a("NORMAL_PK_MODE", 0);
        f14700d = aVar;
        a aVar2 = new a("MULTI_PK_MODE", 1);
        f14701e = aVar2;
        a aVar3 = new a("NORMAL_4_MODE", 2);
        f14702f = aVar3;
        a aVar4 = new a("NORMAL_5_9_MULTI_MODE", 3);
        f14703g = aVar4;
        a aVar5 = new a("NORMAL_FOCUS", 4);
        f14704h = aVar5;
        a aVar6 = new a("GRAB_EMPTY", 5);
        f14705i = aVar6;
        a aVar7 = new a("GRAB_9_MODE", 6);
        f14706m = aVar7;
        a aVar8 = new a("GRAB_9_SINGLE_PK_MODE", 7);
        f14707n = aVar8;
        a aVar9 = new a("GRAB_9_TEAM_PK_MODE", 8);
        f14708o = aVar9;
        a aVar10 = new a("CROSS_ROOM_TEAM_PK_MODE", 9);
        f14709p = aVar10;
        a aVar11 = new a("GRAB_FOCUS_9_MODE", 10);
        f14710q = aVar11;
        a aVar12 = new a("MULTI_VOICE_ROOM", 11);
        f14711r = aVar12;
        a aVar13 = new a("SINGLE_VOICE_ROOM", 12);
        f14712s = aVar13;
        a aVar14 = new a("KTV_ROOM", 13);
        f14713t = aVar14;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14};
        f14714u = aVarArr;
        b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f14714u.clone();
    }
}
