package up2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final f f374696e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f374697f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f374698g;

    /* renamed from: d, reason: collision with root package name */
    public final int f374699d;

    static {
        f fVar = new f("TextureView", 0, 1);
        f374696e = fVar;
        f fVar2 = new f("SurfaceView", 1, 2);
        f374697f = fVar2;
        f[] fVarArr = {fVar, fVar2};
        f374698g = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, int i17) {
        this.f374699d = i17;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f374698g.clone();
    }
}
