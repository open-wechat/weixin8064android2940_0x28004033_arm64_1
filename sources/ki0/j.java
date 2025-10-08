package ki0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f289627d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f289628e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f289629f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j[] f289630g;

    static {
        j jVar = new j("Unknown", 0);
        j jVar2 = new j("StartFailed", 1);
        f289627d = jVar2;
        j jVar3 = new j("UpdateFailed", 2);
        f289628e = jVar3;
        j jVar4 = new j("StopFailed", 3);
        f289629f = jVar4;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4};
        f289630g = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f289630g.clone();
    }
}
