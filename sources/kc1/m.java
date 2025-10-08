package kc1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class m {

    /* renamed from: e, reason: collision with root package name */
    public static final l f288348e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f288349f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f288350g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ m[] f288351h;

    /* renamed from: d, reason: collision with root package name */
    public final int f288352d;

    static {
        m mVar = new m("CANNOT_TRANSLATE", 0, 0);
        f288349f = mVar;
        m mVar2 = new m("CAN_TRANSLATE", 1, 1);
        f288350g = mVar2;
        m[] mVarArr = {mVar, mVar2};
        f288351h = mVarArr;
        wh5.b.a(mVarArr);
        f288348e = new l(null);
    }

    public m(String str, int i16, int i17) {
        this.f288352d = i17;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f288351h.clone();
    }
}
