package kh4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f289538d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f289539e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f289540f;

    /* renamed from: g, reason: collision with root package name */
    public static final o f289541g;

    /* renamed from: h, reason: collision with root package name */
    public static final o f289542h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ o[] f289543i;

    static {
        o oVar = new o("UseDebugPkg", 0);
        f289538d = oVar;
        o oVar2 = new o("UsePreviewPkg", 1);
        f289539e = oVar2;
        o oVar3 = new o("UseResPkg", 2);
        f289540f = oVar3;
        o oVar4 = new o("UseAssetsPkg", 3);
        f289541g = oVar4;
        o oVar5 = new o("FallbackAssetsPkg", 4);
        f289542h = oVar5;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, oVar5};
        f289543i = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f289543i.clone();
    }
}
