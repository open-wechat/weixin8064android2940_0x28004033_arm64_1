package tt1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f366936d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f366937e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f366938f;

    static {
        f fVar = new f("NOTHING", 0, 0);
        f366936d = fVar;
        f fVar2 = new f("CENTERSQAURE", 1, 1);
        f366937e = fVar2;
        f[] fVarArr = {fVar, fVar2};
        f366938f = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, int i17) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f366938f.clone();
    }
}
