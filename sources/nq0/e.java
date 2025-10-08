package nq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f313323d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f313324e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f313325f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f313326g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f313327h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ e[] f313328i;

    static {
        e eVar = new e("InsertAsset", 0);
        f313323d = eVar;
        e eVar2 = new e("NormalTrim", 1);
        f313324e = eVar2;
        e eVar3 = new e("AutoScrollTrim", 2);
        f313325f = eVar3;
        e eVar4 = new e("AutoScrollMove", 3);
        f313326g = eVar4;
        e eVar5 = new e("AnchorNarrationSegment", 4);
        f313327h = eVar5;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5};
        f313328i = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f313328i.clone();
    }
}
