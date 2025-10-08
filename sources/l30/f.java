package l30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f295478d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f295479e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f295480f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f295481g;

    /* renamed from: h, reason: collision with root package name */
    public static final f f295482h;

    /* renamed from: i, reason: collision with root package name */
    public static final f f295483i;

    /* renamed from: m, reason: collision with root package name */
    public static final f f295484m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ f[] f295485n;

    static {
        f fVar = new f("Start", 0);
        f295478d = fVar;
        f fVar2 = new f("Prepare", 1);
        f295479e = fVar2;
        f fVar3 = new f("CheckCDN", 2);
        f295480f = fVar3;
        f fVar4 = new f("Download", 3);
        f295481g = fVar4;
        f fVar5 = new f("TransformImg", 4);
        f295482h = fVar5;
        f fVar6 = new f("Upload", 5);
        f295483i = fVar6;
        f fVar7 = new f("Finish", 6);
        f295484m = fVar7;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7};
        f295485n = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f295485n.clone();
    }
}
