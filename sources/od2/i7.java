package od2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class i7 {

    /* renamed from: d, reason: collision with root package name */
    public static final i7 f318269d;

    /* renamed from: e, reason: collision with root package name */
    public static final i7 f318270e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ i7[] f318271f;

    static {
        i7 i7Var = new i7("ToSing", 0);
        f318269d = i7Var;
        i7 i7Var2 = new i7("HasSung", 1);
        f318270e = i7Var2;
        i7[] i7VarArr = {i7Var, i7Var2};
        f318271f = i7VarArr;
        wh5.b.a(i7VarArr);
    }

    public i7(String str, int i16) {
    }

    public static i7 valueOf(String str) {
        return (i7) Enum.valueOf(i7.class, str);
    }

    public static i7[] values() {
        return (i7[]) f318271f.clone();
    }
}
