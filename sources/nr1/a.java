package nr1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f313395d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f313396e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f313397f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f313398g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f313399h;

    static {
        a aVar = new a("ON_RESUME", 0);
        f313395d = aVar;
        a aVar2 = new a("ON_PAUSE", 1);
        f313396e = aVar2;
        a aVar3 = new a("ON_DESTROY_VIEW", 2);
        f313397f = aVar3;
        a aVar4 = new a("ON_DESTROY", 3);
        f313398g = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
        f313399h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f313399h.clone();
    }
}
