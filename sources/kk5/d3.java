package kk5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class d3 {

    /* renamed from: f, reason: collision with root package name */
    public static final d3 f291134f;

    /* renamed from: g, reason: collision with root package name */
    public static final d3 f291135g;

    /* renamed from: h, reason: collision with root package name */
    public static final d3 f291136h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ d3[] f291137i;

    /* renamed from: d, reason: collision with root package name */
    public final String f291138d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f291139e;

    static {
        d3 d3Var = new d3("INVARIANT", 0, "", true, true, 0);
        f291134f = d3Var;
        d3 d3Var2 = new d3("IN_VARIANCE", 1, "in", true, false, -1);
        f291135g = d3Var2;
        d3 d3Var3 = new d3("OUT_VARIANCE", 2, "out", false, true, 1);
        f291136h = d3Var3;
        d3[] d3VarArr = {d3Var, d3Var2, d3Var3};
        f291137i = d3VarArr;
        wh5.b.a(d3VarArr);
    }

    public d3(String str, int i16, String str2, boolean z16, boolean z17, int i17) {
        this.f291138d = str2;
        this.f291139e = z17;
    }

    public static d3 valueOf(String str) {
        return (d3) Enum.valueOf(d3.class, str);
    }

    public static d3[] values() {
        return (d3[]) f291137i.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f291138d;
    }
}
