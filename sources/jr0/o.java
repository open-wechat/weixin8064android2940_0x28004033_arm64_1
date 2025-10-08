package jr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f282767d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f282768e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f282769f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o[] f282770g;

    static {
        o oVar = new o("TEMPLATE", 0);
        f282767d = oVar;
        o oVar2 = new o("FOLLOW", 1);
        f282768e = oVar2;
        o oVar3 = new o("MUSIC_PANEL", 2);
        f282769f = oVar3;
        o[] oVarArr = {oVar, oVar2, oVar3};
        f282770g = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f282770g.clone();
    }
}
