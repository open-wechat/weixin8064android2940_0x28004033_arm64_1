package lh1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f298089d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f298090e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f298091f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f298092g;

    static {
        a aVar = new a("SUPPORTED", 0);
        f298089d = aVar;
        a aVar2 = new a("UNSUPPORTED", 1);
        f298090e = aVar2;
        a aVar3 = new a("UNKNOWN", 2);
        f298091f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f298092g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f298092g.clone();
    }
}
