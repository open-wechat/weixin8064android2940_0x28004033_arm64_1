package kh1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final f f289465e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f289466f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f289467g;

    /* renamed from: h, reason: collision with root package name */
    public static final f f289468h;

    /* renamed from: i, reason: collision with root package name */
    public static final f f289469i;

    /* renamed from: m, reason: collision with root package name */
    public static final f f289470m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ f[] f289471n;

    /* renamed from: d, reason: collision with root package name */
    public final int f289472d;

    static {
        f fVar = new f("ERROR_OK", 0, 0);
        f289465e = fVar;
        f fVar2 = new f("GENERAL_ERROR", 1, -1);
        f289466f = fVar2;
        f fVar3 = new f("FILE_NOT_FOUND", 2, -2);
        f289467g = fVar3;
        f fVar4 = new f("FILE_TYPE_ERROR", 3, -3);
        f289468h = fVar4;
        f fVar5 = new f("OPEN_STREAM_FAILED", 4, -4);
        f289469i = fVar5;
        f fVar6 = new f("MAKE_DIR_FAILED", 5, -5);
        f289470m = fVar6;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6};
        f289471n = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, int i17) {
        this.f289472d = i17;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f289471n.clone();
    }
}
