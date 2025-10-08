package h21;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c2 {

    /* renamed from: d, reason: collision with root package name */
    public static final c2 f258131d;

    /* renamed from: e, reason: collision with root package name */
    public static final c2 f258132e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c2[] f258133f;

    static {
        c2 c2Var = new c2("NORMAL", 0);
        f258131d = c2Var;
        c2 c2Var2 = new c2("APP_BRAND", 1);
        f258132e = c2Var2;
        c2[] c2VarArr = {c2Var, c2Var2};
        f258133f = c2VarArr;
        wh5.b.a(c2VarArr);
    }

    public c2(String str, int i16) {
    }

    public static c2 valueOf(String str) {
        return (c2) Enum.valueOf(c2.class, str);
    }

    public static c2[] values() {
        return (c2[]) f258133f.clone();
    }
}
