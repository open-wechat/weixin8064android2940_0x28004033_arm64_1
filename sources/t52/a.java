package t52;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f361578d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f361579e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f361580f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f361581g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f361582h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f361583i;

    /* renamed from: m, reason: collision with root package name */
    public static final a f361584m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ a[] f361585n;

    static {
        a aVar = new a("ON_CREATE", 0);
        f361578d = aVar;
        a aVar2 = new a("ON_START", 1);
        f361579e = aVar2;
        a aVar3 = new a("ON_RESUME", 2);
        f361580f = aVar3;
        a aVar4 = new a("ON_PAUSE", 3);
        f361581g = aVar4;
        a aVar5 = new a("ON_STOP", 4);
        f361582h = aVar5;
        a aVar6 = new a("ON_DESTROY", 5);
        f361583i = aVar6;
        a aVar7 = new a("ON_ANY", 6);
        f361584m = aVar7;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
        f361585n = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f361585n.clone();
    }
}
