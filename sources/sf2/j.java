package sf2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f355417d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f355418e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f355419f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j[] f355420g;

    static {
        j jVar = new j("OK", 0);
        f355417d = jVar;
        j jVar2 = new j("EXCEED_LIMIT", 1);
        f355418e = jVar2;
        j jVar3 = new j("RANGE_OVERLAP", 2);
        f355419f = jVar3;
        j[] jVarArr = {jVar, jVar2, jVar3};
        f355420g = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f355420g.clone();
    }
}
