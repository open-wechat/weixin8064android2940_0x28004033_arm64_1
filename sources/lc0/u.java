package lc0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class u {

    /* renamed from: e, reason: collision with root package name */
    public static final u f297410e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f297411f;

    /* renamed from: g, reason: collision with root package name */
    public static final u f297412g;

    /* renamed from: h, reason: collision with root package name */
    public static final u f297413h;

    /* renamed from: i, reason: collision with root package name */
    public static final u f297414i;

    /* renamed from: m, reason: collision with root package name */
    public static final u f297415m;

    /* renamed from: n, reason: collision with root package name */
    public static final u f297416n;

    /* renamed from: o, reason: collision with root package name */
    public static final u f297417o;

    /* renamed from: p, reason: collision with root package name */
    public static final u f297418p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ u[] f297419q;

    /* renamed from: d, reason: collision with root package name */
    public final int f297420d;

    static {
        u uVar = new u("APP_VOIP", 0, 0);
        f297410e = uVar;
        u uVar2 = new u("APP_ZPBQ", 1, 1);
        f297411f = uVar2;
        u uVar3 = new u("APP_LIVEVLOG", 2, 2);
        f297412g = uVar3;
        u uVar4 = new u("APP_LIVEVLOG_HIGHRANK", 3, 3);
        f297413h = uVar4;
        u uVar5 = new u("APP_VOIP_HIGHRANK", 4, 4);
        f297414i = uVar5;
        u uVar6 = new u("APP_SIGHTCAMERACAP", 5, 5);
        f297415m = uVar6;
        u uVar7 = new u("APP_LIVEPUSHER", 6, 6);
        f297416n = uVar7;
        u uVar8 = new u("APP_CHATSEARCH", 7, 7);
        u uVar9 = new u("APP_MIAOJIAN", 8, 8);
        f297417o = uVar9;
        u uVar10 = new u("APP_UNSPECIFIED", 9, 100);
        f297418p = uVar10;
        u[] uVarArr = {uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7, uVar8, uVar9, uVar10};
        f297419q = uVarArr;
        wh5.b.a(uVarArr);
    }

    public u(String str, int i16, int i17) {
        this.f297420d = i17;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f297419q.clone();
    }
}
