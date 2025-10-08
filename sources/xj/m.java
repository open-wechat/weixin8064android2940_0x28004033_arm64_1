package xj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class m {

    /* renamed from: e, reason: collision with root package name */
    public static final l f424055e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f424056f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ m[] f424057g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f424058h;

    /* renamed from: d, reason: collision with root package name */
    public final int f424059d;

    static {
        m mVar = new m("OPEN_IMAGE", 0, 1);
        f424056f = mVar;
        m[] mVarArr = {mVar, new m("OPEN_MP_PUBLISH", 1, 2), new m("OPEN_MP_ARTICLE", 2, 3), new m("OPEN_REGISTER_PAGE", 3, 4), new m("OPEN_WEAPP", 4, 5)};
        f424057g = mVarArr;
        f424058h = wh5.b.a(mVarArr);
        f424055e = new l(null);
    }

    public m(String str, int i16, int i17) {
        this.f424059d = i17;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f424057g.clone();
    }
}
