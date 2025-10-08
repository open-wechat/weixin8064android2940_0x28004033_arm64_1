package gz2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f257158e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f257159f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f257160g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ e[] f257161h;

    /* renamed from: d, reason: collision with root package name */
    public final int f257162d;

    static {
        e eVar = new e("LOGIN_TYPE_DEFAULT", 0, 0);
        f257158e = eVar;
        e eVar2 = new e("LOGIN_TYPE_BOTH", 1, 1);
        f257159f = eVar2;
        e eVar3 = new e("LOGIN_TYPE_WATCH_ONLY", 2, 2);
        f257160g = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        f257161h = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16, int i17) {
        this.f257162d = i17;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f257161h.clone();
    }
}
