package ph4;

import com.tencent.shadow.dynamic.host.FailedException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f327338e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f327339f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f327340g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f327341h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f327342i;

    /* renamed from: m, reason: collision with root package name */
    public static final a f327343m;

    /* renamed from: n, reason: collision with root package name */
    public static final a f327344n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f327345o;

    /* renamed from: p, reason: collision with root package name */
    public static final a f327346p;

    /* renamed from: q, reason: collision with root package name */
    public static final a f327347q;

    /* renamed from: r, reason: collision with root package name */
    public static final a f327348r;

    /* renamed from: s, reason: collision with root package name */
    public static final a f327349s;

    /* renamed from: t, reason: collision with root package name */
    public static final a f327350t;

    /* renamed from: u, reason: collision with root package name */
    public static final a f327351u;

    /* renamed from: v, reason: collision with root package name */
    public static final a f327352v;

    /* renamed from: w, reason: collision with root package name */
    public static final a f327353w;

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ a[] f327354x;

    /* renamed from: d, reason: collision with root package name */
    public final int f327355d;

    static {
        a aVar = new a("default", 0, 0);
        a aVar2 = new a("expose", 1, 2000);
        f327338e = aVar2;
        a aVar3 = new a("clickYBAd", 2, FailedException.ERROR_PLUGIN_PROCESS_LOADER_NOT_LOADED);
        f327339f = aVar3;
        a aVar4 = new a("jumpToAiSearch", 3, 3040);
        f327340g = aVar4;
        a aVar5 = new a("clickSearch", 4, 3013);
        f327341h = aVar5;
        a aVar6 = new a("clickCheck", 5, 3233);
        f327342i = aVar6;
        a aVar7 = new a("cancelCheck", 6, 3234);
        f327343m = aVar7;
        a aVar8 = new a("clickVoice", 7, 3243);
        f327344n = aVar8;
        a aVar9 = new a("clickSheet", 8, 3404);
        f327345o = aVar9;
        a aVar10 = new a("cancelSheet", 9, 3405);
        f327346p = aVar10;
        a aVar11 = new a("clickAction", 10, 3406);
        f327347q = aVar11;
        a aVar12 = new a("dialogShowInstalled", 11, 3406);
        f327348r = aVar12;
        a aVar13 = new a("dialogConfirm", 12, 3404);
        f327349s = aVar13;
        a aVar14 = new a("dialogCancel", 13, 3405);
        f327350t = aVar14;
        a aVar15 = new a("refresh", 14, 3409);
        f327351u = aVar15;
        a aVar16 = new a("jumpToYuanbaoNotInstalled", 15, 3022);
        f327352v = aVar16;
        a aVar17 = new a("exit", 16, 5004);
        f327353w = aVar17;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, new a("toLarge", 17, 5015)};
        f327354x = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        this.f327355d = i17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f327354x.clone();
    }
}
