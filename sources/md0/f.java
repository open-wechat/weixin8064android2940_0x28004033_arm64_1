package md0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f303896d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f303897e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f303898f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f303899g;

    static {
        f fVar = new f("Unknown", 0);
        f fVar2 = new f("PostDelayed", 1);
        f303896d = fVar2;
        f fVar3 = new f("OnSurfaceTextureUpdated", 2);
        f303897e = fVar3;
        f fVar4 = new f("OnNextFrameDisplayed", 3);
        f303898f = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        f303899g = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f303899g.clone();
    }
}
