package fs0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class m {

    /* renamed from: e, reason: collision with root package name */
    public static final m f232995e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f232996f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f232997g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ m[] f232998h;

    /* renamed from: d, reason: collision with root package name */
    public final int f232999d;

    static {
        m mVar = new m("EXPOSE", 0, 1);
        f232995e = mVar;
        m mVar2 = new m("POSITIVE_CLICK", 1, 2);
        f232996f = mVar2;
        m mVar3 = new m("NEGATIVE_CLICK", 2, 3);
        f232997g = mVar3;
        m[] mVarArr = {mVar, mVar2, mVar3};
        f232998h = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16, int i17) {
        this.f232999d = i17;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f232998h.clone();
    }
}
