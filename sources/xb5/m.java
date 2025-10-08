package xb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final m f422282d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f422283e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f422284f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f422285g;

    /* renamed from: h, reason: collision with root package name */
    public static final m f422286h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ m[] f422287i;

    static {
        m mVar = new m(oa.b.SUCCESS, 0);
        f422282d = mVar;
        m mVar2 = new m("noEnoughWecoin", 1);
        f422283e = mVar2;
        m mVar3 = new m("quotaIntercept", 2);
        f422284f = mVar3;
        m mVar4 = new m("pkgGiftEmpty", 3);
        f422285g = mVar4;
        m mVar5 = new m("invaildGift", 4);
        f422286h = mVar5;
        m[] mVarArr = {mVar, mVar2, mVar3, mVar4, mVar5};
        f422287i = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f422287i.clone();
    }
}
