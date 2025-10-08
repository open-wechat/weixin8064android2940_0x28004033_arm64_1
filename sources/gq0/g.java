package gq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f255309d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f255310e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f255311f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g[] f255312g;

    static {
        g gVar = new g("UNINITIALIZED", 0);
        f255309d = gVar;
        g gVar2 = new g("RECOGNIZING", 1);
        f255310e = gVar2;
        g gVar3 = new g("CAPTION_TIMELINE", 2);
        f255311f = gVar3;
        g[] gVarArr = {gVar, gVar2, gVar3};
        f255312g = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f255312g.clone();
    }
}
