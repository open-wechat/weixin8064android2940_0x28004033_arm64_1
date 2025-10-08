package vj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ba {

    /* renamed from: e, reason: collision with root package name */
    public static final ba f382964e;

    /* renamed from: f, reason: collision with root package name */
    public static final ba f382965f;

    /* renamed from: g, reason: collision with root package name */
    public static final ba f382966g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ba[] f382967h;

    /* renamed from: d, reason: collision with root package name */
    public final int f382968d;

    static {
        ba baVar = new ba("Click_X_Close", 0, 1);
        f382964e = baVar;
        ba baVar2 = new ba("Timer_Shutdown", 1, 3);
        ba baVar3 = new ba("Replaced", 2, 4);
        f382965f = baVar3;
        ba baVar4 = new ba("Other", 3, 99);
        f382966g = baVar4;
        ba[] baVarArr = {baVar, baVar2, baVar3, baVar4};
        f382967h = baVarArr;
        wh5.b.a(baVarArr);
    }

    public ba(String str, int i16, int i17) {
        this.f382968d = i17;
    }

    public static ba valueOf(String str) {
        return (ba) Enum.valueOf(ba.class, str);
    }

    public static ba[] values() {
        return (ba[]) f382967h.clone();
    }
}
