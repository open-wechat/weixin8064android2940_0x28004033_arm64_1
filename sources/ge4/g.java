package ge4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f237830d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f237831e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f237832f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g[] f237833g;

    static {
        g gVar = new g("fail", 0);
        f237830d = gVar;
        g gVar2 = new g("cancel", 1);
        f237831e = gVar2;
        g gVar3 = new g(oa.b.SUCCESS, 2);
        f237832f = gVar3;
        g[] gVarArr = {gVar, gVar2, gVar3};
        f237833g = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f237833g.clone();
    }
}
