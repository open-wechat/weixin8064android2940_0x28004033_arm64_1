package y00;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f428569d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f428570e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f428571f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f428572g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f428573h;

    static {
        a aVar = new a("LIVE_END_PAGE", 0);
        f428569d = aVar;
        a aVar2 = new a("SNS_AD", 1);
        f428570e = aVar2;
        a aVar3 = new a("SNS", 2);
        f428571f = aVar3;
        a aVar4 = new a("LIVE_CLOSE_SQUARE_RECOM", 3);
        a aVar5 = new a("NOTICE", 4);
        f428572g = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        f428573h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f428573h.clone();
    }
}
