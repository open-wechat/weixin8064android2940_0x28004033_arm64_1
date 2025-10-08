package sj4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final f f356838e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f356839f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f356840g;

    /* renamed from: h, reason: collision with root package name */
    public static final f f356841h;

    /* renamed from: i, reason: collision with root package name */
    public static final f f356842i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ f[] f356843m;

    /* renamed from: d, reason: collision with root package name */
    public final int f356844d;

    static {
        f fVar = new f("MANIFEST", 0, 1);
        f356838e = fVar;
        f fVar2 = new f("CONTENT", 1, 2);
        f356839f = fVar2;
        f fVar3 = new f("RESOURCE", 2, 3);
        f fVar4 = new f("WXA_PKG_RESOURCE_BY_APPID", 3, 4);
        f356840g = fVar4;
        f fVar5 = new f("PKG_URL_RESOURCE_WXA_PKG", 4, 7);
        f356841h = fVar5;
        f fVar6 = new f("PKG_URL_RESOURCE_WX_PREFETCH_CONFIG_FILE", 5, 8);
        f356842i = fVar6;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6};
        f356843m = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, int i17) {
        this.f356844d = i17;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f356843m.clone();
    }
}
