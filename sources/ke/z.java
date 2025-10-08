package ke;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class z {

    /* renamed from: d, reason: collision with root package name */
    public static final z f288730d;

    /* renamed from: e, reason: collision with root package name */
    public static final z f288731e;

    /* renamed from: f, reason: collision with root package name */
    public static final z f288732f;

    /* renamed from: g, reason: collision with root package name */
    public static final z f288733g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ z[] f288734h;

    static {
        z zVar = new z("Legacy", 0);
        f288730d = zVar;
        z zVar2 = new z("WxSwapSurface", 1);
        f288731e = zVar2;
        z zVar3 = new z("TwoViewSwitch", 2);
        f288732f = zVar3;
        z zVar4 = new z("TextureViewAlways", 3);
        f288733g = zVar4;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4};
        f288734h = zVarArr;
        wh5.b.a(zVarArr);
    }

    public z(String str, int i16) {
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f288734h.clone();
    }
}
