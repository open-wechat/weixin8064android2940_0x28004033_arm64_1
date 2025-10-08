package y45;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f429833d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ g[] f429834e;

    static {
        g gVar = new g("CENTER", 0);
        g gVar2 = new g("ABOVE", 1);
        f429833d = gVar2;
        g[] gVarArr = {gVar, gVar2, new g("BELOW", 2), new g("ALIGN_TOP", 3), new g("ALIGN_BOTTOM", 4)};
        f429834e = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f429834e.clone();
    }
}
