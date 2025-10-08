package xr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final f f427209e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f427210f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f427211g;

    /* renamed from: d, reason: collision with root package name */
    public final int f427212d;

    static {
        f fVar = new f("ChunJie", 0, 0);
        f427209e = fVar;
        f fVar2 = new f("ImageExt", 1, 1);
        f427210f = fVar2;
        f[] fVarArr = {fVar, fVar2};
        f427211g = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, int i17) {
        this.f427212d = i17;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f427211g.clone();
    }
}
