package st2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f358919d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f358920e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f358921f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o[] f358922g;

    static {
        o oVar = new o("UNKNOWN", 0);
        f358919d = oVar;
        o oVar2 = new o("NO", 1);
        f358920e = oVar2;
        o oVar3 = new o("YES", 2);
        f358921f = oVar3;
        o[] oVarArr = {oVar, oVar2, oVar3};
        f358922g = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f358922g.clone();
    }
}
