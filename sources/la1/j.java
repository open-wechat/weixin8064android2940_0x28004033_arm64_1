package la1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    public static final i f297005e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f297006f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f297007g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ j[] f297008h;

    /* renamed from: d, reason: collision with root package name */
    public final int f297009d;

    static {
        j jVar = new j("Offline", 0, 0);
        f297006f = jVar;
        j jVar2 = new j("Guest", 1, 1);
        f297007g = jVar2;
        j[] jVarArr = {jVar, jVar2};
        f297008h = jVarArr;
        wh5.b.a(jVarArr);
        f297005e = new i(null);
    }

    public j(String str, int i16, int i17) {
        this.f297009d = i17;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f297008h.clone();
    }
}
