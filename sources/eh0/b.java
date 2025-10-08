package eh0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f221301d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f221302e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f221303f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f221304g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f221305h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f221306i;

    /* renamed from: m, reason: collision with root package name */
    public static final b f221307m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f221308n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ b[] f221309o;

    static {
        b bVar = new b("OnTabCreate", 0);
        f221301d = bVar;
        b bVar2 = new b("OnTabResume", 1);
        f221302e = bVar2;
        b bVar3 = new b("OnTabSwitchIn", 2);
        f221303f = bVar3;
        b bVar4 = new b("OnTabSwitchOut", 3);
        f221304g = bVar4;
        b bVar5 = new b("OnTabPause", 4);
        f221305h = bVar5;
        b bVar6 = new b("OnTabDestroy", 5);
        f221306i = bVar6;
        b bVar7 = new b("OnTabFromUnExposeToExpose", 6);
        f221307m = bVar7;
        b bVar8 = new b("OnTabFromExposeToUnExpose", 7);
        f221308n = bVar8;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8};
        f221309o = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f221309o.clone();
    }
}
