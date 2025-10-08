package f64;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static final k f226119e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f226120f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f226121g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k[] f226122h;

    /* renamed from: d, reason: collision with root package name */
    public final int f226123d;

    static {
        k kVar = new k("EXIT_PAGE_CLOSE_BUTTON", 0, 1);
        f226119e = kVar;
        k kVar2 = new k("EXIT_PAGE_ALERT_CONFIRM", 1, 2);
        f226120f = kVar2;
        k kVar3 = new k("EXIT_PAGE_OTHER", 2, 3);
        f226121g = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        f226122h = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, int i17) {
        this.f226123d = i17;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f226122h.clone();
    }
}
