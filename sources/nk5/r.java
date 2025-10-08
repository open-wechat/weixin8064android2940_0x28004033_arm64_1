package nk5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class r {

    /* renamed from: e, reason: collision with root package name */
    public static final r f312518e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f312519f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f312520g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ r[] f312521h;

    /* renamed from: d, reason: collision with root package name */
    public final String f312522d;

    static {
        r rVar = new r("IN", 0, "in");
        f312518e = rVar;
        r rVar2 = new r("OUT", 1, "out");
        f312519f = rVar2;
        r rVar3 = new r("INV", 2, "");
        f312520g = rVar3;
        r[] rVarArr = {rVar, rVar2, rVar3};
        f312521h = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16, String str2) {
        this.f312522d = str2;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f312521h.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f312522d;
    }
}
