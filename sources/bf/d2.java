package bf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class d2 {

    /* renamed from: d, reason: collision with root package name */
    public static final d2 f14899d;

    /* renamed from: e, reason: collision with root package name */
    public static final d2 f14900e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d2[] f14901f;

    static {
        d2 d2Var = new d2("VOD", 0);
        f14899d = d2Var;
        d2 d2Var2 = new d2("LIVE", 1);
        f14900e = d2Var2;
        d2[] d2VarArr = {d2Var, d2Var2};
        f14901f = d2VarArr;
        wh5.b.a(d2VarArr);
    }

    public d2(String str, int i16) {
    }

    public static d2 valueOf(String str) {
        return (d2) Enum.valueOf(d2.class, str);
    }

    public static d2[] values() {
        return (d2[]) f14901f.clone();
    }
}
