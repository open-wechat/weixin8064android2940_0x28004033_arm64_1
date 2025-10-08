package lj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f298446d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f298447e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f298448f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j[] f298449g;

    static {
        j jVar = new j("PROPERTY", 0);
        f298446d = jVar;
        j jVar2 = new j("BACKING_FIELD", 1);
        f298447e = jVar2;
        j jVar3 = new j("DELEGATE_FIELD", 2);
        f298448f = jVar3;
        j[] jVarArr = {jVar, jVar2, jVar3};
        f298449g = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f298449g.clone();
    }
}
