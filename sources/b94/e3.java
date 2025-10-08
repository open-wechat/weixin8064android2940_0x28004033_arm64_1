package b94;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class e3 {

    /* renamed from: d, reason: collision with root package name */
    public static final d3 f13457d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e3[] f13458e;

    static {
        e3[] e3VarArr = {new e3("Insert", 0, 1), new e3("Remove", 1, 2), new e3("Replace", 2, 3), new e3("ReorderToFirst", 3, 4), new e3("MAX", 4, 4), new e3("MIN", 5, 1), new e3("COUNT", 6, 4)};
        f13458e = e3VarArr;
        wh5.b.a(e3VarArr);
        f13457d = new d3(null);
    }

    public e3(String str, int i16, int i17) {
    }

    public static e3 valueOf(String str) {
        return (e3) Enum.valueOf(e3.class, str);
    }

    public static e3[] values() {
        return (e3[]) f13458e.clone();
    }
}
