package b94;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final i f13471d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f13472e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f13473f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j[] f13474g;

    static {
        j jVar = new j("REQUEST", 0, 1);
        f13472e = jVar;
        j jVar2 = new j("RELEASE", 1, 2);
        f13473f = jVar2;
        j[] jVarArr = {jVar, jVar2, new j("MAX", 2, 2), new j("MIN", 3, 1), new j("COUNT", 4, 2)};
        f13474g = jVarArr;
        wh5.b.a(jVarArr);
        f13471d = new i(null);
    }

    public j(String str, int i16, int i17) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f13474g.clone();
    }
}
