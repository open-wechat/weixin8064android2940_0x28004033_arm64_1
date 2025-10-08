package hd2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f260626d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ g[] f260627e;

    static {
        g gVar = new g("AUTO_CHECK_WHEN_APP_START", 0, 1);
        g gVar2 = new g("AUTO_CHECK_WHEN_FIRST_ENTER_LIVE", 1, 2);
        g gVar3 = new g("LAZY_CHECK", 2, 3);
        f260626d = gVar3;
        g[] gVarArr = {gVar, gVar2, gVar3};
        f260627e = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16, int i17) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f260627e.clone();
    }
}
