package bk1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o[] f16633d;

    static {
        o[] oVarArr = {new o("RECOMMEND_FEEDS_UNDEFINED", 0, 0), new o("RECOMMEND_FEEDS_CLOSE", 1, 1), new o("RECOMMEND_FEEDS_OPEN", 2, 2)};
        f16633d = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16, int i17) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f16633d.clone();
    }
}
