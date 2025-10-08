package ge4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f237845d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f237846e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f237847f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j[] f237848g;

    static {
        j jVar = new j("Default", 0);
        f237845d = jVar;
        j jVar2 = new j("NoMoney", 1);
        f237846e = jVar2;
        j jVar3 = new j("Intercept", 2);
        f237847f = jVar3;
        j[] jVarArr = {jVar, jVar2, jVar3};
        f237848g = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f237848g.clone();
    }
}
