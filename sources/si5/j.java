package si5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f356712d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ j[] f356713e;

    static {
        j jVar = new j("FROM_DEPENDENCIES", 0);
        f356712d = jVar;
        j[] jVarArr = {jVar, new j("FROM_CLASS_LOADER", 1), new j("FALLBACK", 2)};
        f356713e = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f356713e.clone();
    }
}
