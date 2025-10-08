package ap0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f8453d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f8454e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ j[] f8455f;

    static {
        j jVar = new j("NARRATION", 0);
        f8453d = jVar;
        j jVar2 = new j("TEXT_READ", 1);
        f8454e = jVar2;
        j[] jVarArr = {jVar, jVar2};
        f8455f = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f8455f.clone();
    }
}
