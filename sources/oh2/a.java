package oh2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f319583d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f319584e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f319585f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f319586g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f319587h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ a[] f319588i;

    static {
        a aVar = new a("IDLE", 0);
        f319583d = aVar;
        a aVar2 = new a("LOADING", 1);
        f319584e = aVar2;
        a aVar3 = new a("DISABLE", 2);
        a aVar4 = new a("EXPIRED", 3);
        f319585f = aVar4;
        a aVar5 = new a("FAILED", 4);
        f319586g = aVar5;
        a aVar6 = new a("OK", 5);
        f319587h = aVar6;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
        f319588i = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f319588i.clone();
    }
}
