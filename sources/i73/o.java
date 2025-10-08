package i73;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f268061d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f268062e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f268063f;

    /* renamed from: g, reason: collision with root package name */
    public static final o f268064g;

    /* renamed from: h, reason: collision with root package name */
    public static final o f268065h;

    /* renamed from: i, reason: collision with root package name */
    public static final o f268066i;

    /* renamed from: m, reason: collision with root package name */
    public static final o f268067m;

    /* renamed from: n, reason: collision with root package name */
    public static final o f268068n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ o[] f268069o;

    static {
        o oVar = new o("Init", 0);
        f268061d = oVar;
        o oVar2 = new o("Prepare", 1);
        f268062e = oVar2;
        o oVar3 = new o("SendFirstCgi", 2);
        f268063f = oVar3;
        o oVar4 = new o("UploadAttach", 3);
        f268064g = oVar4;
        o oVar5 = new o("SendCgi", 4);
        f268065h = oVar5;
        o oVar6 = new o("UpdateMsg", 5);
        f268066i = oVar6;
        o oVar7 = new o("Finish", 6);
        f268067m = oVar7;
        o oVar8 = new o("Cancel", 7);
        f268068n = oVar8;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8};
        f268069o = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f268069o.clone();
    }
}
