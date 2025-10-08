package k91;

import b71.f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f287800d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f287801e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f287802f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f287803g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f287804h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f287805i;

    /* renamed from: m, reason: collision with root package name */
    public static final b f287806m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f287807n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ b[] f287808o;

    static {
        b bVar = new b("NeedLatestVersion", 0);
        f287800d = bVar;
        b bVar2 = new b("LocalVersionFallback", 1);
        f287801e = bVar2;
        b bVar3 = new b("UpdateApp", 2);
        f287802f = bVar3;
        b bVar4 = new b("WxaMigrate", 3);
        f287803g = bVar4;
        b bVar5 = new b("WeakNetReload", 4);
        f287804h = bVar5;
        b bVar6 = new b("FallbackErrorReload", 5);
        f287805i = bVar6;
        b bVar7 = new b("NeedLatestVersionByLaunchParams", 6);
        f287806m = bVar7;
        b bVar8 = new b("JsApiNavigateToMiniProgram", 7);
        f287807n = bVar8;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8};
        f287808o = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f287808o.clone();
    }

    public final String h() {
        return a.f287799a[ordinal()] == 1 ? f.NAME : name();
    }
}
