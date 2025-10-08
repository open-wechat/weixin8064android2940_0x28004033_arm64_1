package wy;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f418079e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f418080f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f418081g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f418082h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f418083i;

    /* renamed from: m, reason: collision with root package name */
    public static final b f418084m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ b[] f418085n;

    /* renamed from: d, reason: collision with root package name */
    public final int f418086d;

    static {
        b bVar = new b("CUSTOM", 0, 0);
        f418079e = bVar;
        b bVar2 = new b("APP_MESSAGE", 1, 1);
        f418080f = bVar2;
        b bVar3 = new b("TIMELINE", 2, 2);
        f418081g = bVar3;
        b bVar4 = new b("COPY_LINK", 3, 3);
        f418082h = bVar4;
        b bVar5 = new b("COMPLAINT", 4, 4);
        f418083i = bVar5;
        b bVar6 = new b("SEARCH", 5, 5);
        f418084m = bVar6;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
        f418085n = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f418086d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f418085n.clone();
    }
}
