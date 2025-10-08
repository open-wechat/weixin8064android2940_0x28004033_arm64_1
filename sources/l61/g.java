package l61;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f296137d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f296138e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ g[] f296139f;

    static {
        g gVar = new g("LANDSCAPE", 0);
        f296137d = gVar;
        g gVar2 = new g("PORTRAIT", 1);
        f296138e = gVar2;
        g[] gVarArr = {gVar, gVar2};
        f296139f = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f296139f.clone();
    }
}
