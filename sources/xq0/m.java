package xq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class m {

    /* renamed from: e, reason: collision with root package name */
    public static final m f426532e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f426533f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f426534g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ m[] f426535h;

    /* renamed from: d, reason: collision with root package name */
    public final int f426536d;

    static {
        m mVar = new m("kFinderAiGenderTypeMale", 0, 1);
        f426532e = mVar;
        m mVar2 = new m("kFinderAiGenderTypeFemale", 1, 2);
        f426533f = mVar2;
        m mVar3 = new m("kFinderAiGenderTypeUnknown", 2, 3);
        f426534g = mVar3;
        m[] mVarArr = {mVar, mVar2, mVar3};
        f426535h = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16, int i17) {
        this.f426536d = i17;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f426535h.clone();
    }
}
