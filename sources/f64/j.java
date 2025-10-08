package f64;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    public static final j f226114e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f226115f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f226116g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ j[] f226117h;

    /* renamed from: d, reason: collision with root package name */
    public final int f226118d;

    static {
        j jVar = new j("ExitAlertClickOption_NONE", 0, 0);
        f226114e = jVar;
        j jVar2 = new j("ExitAlertClickOption_CANCEL", 1, 1);
        f226115f = jVar2;
        j jVar3 = new j("ExitAlertClickOption_CONFIRM", 2, 2);
        f226116g = jVar3;
        j[] jVarArr = {jVar, jVar2, jVar3};
        f226117h = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16, int i17) {
        this.f226118d = i17;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f226117h.clone();
    }
}
