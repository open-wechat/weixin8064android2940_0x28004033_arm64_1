package fj2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f229732d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f229733e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f229734f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g[] f229735g;

    static {
        g gVar = new g("RESULT_REJECT", 0);
        f229732d = gVar;
        g gVar2 = new g("RESULT_AGREE", 1);
        f229733e = gVar2;
        g gVar3 = new g("RESULT_SUCCESS", 2);
        f229734f = gVar3;
        g[] gVarArr = {gVar, gVar2, gVar3};
        f229735g = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f229735g.clone();
    }
}
