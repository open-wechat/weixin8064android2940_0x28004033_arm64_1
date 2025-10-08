package fp0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final d f232526e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f232527f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e[] f232528g;

    /* renamed from: d, reason: collision with root package name */
    public final int f232529d;

    static {
        e eVar = new e("FILTER", 0, 1);
        f232527f = eVar;
        e[] eVarArr = {eVar, new e("DIVIDER", 1, 0)};
        f232528g = eVarArr;
        wh5.b.a(eVarArr);
        f232526e = new d(null);
    }

    public e(String str, int i16, int i17) {
        this.f232529d = i17;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f232528g.clone();
    }
}
