package vh0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final m f381719d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f381720e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f381721f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f381722g;

    /* renamed from: h, reason: collision with root package name */
    public static final m f381723h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ m[] f381724i;

    static {
        m mVar = new m("NORMAL_MODE", 0);
        f381719d = mVar;
        m mVar2 = new m("FLOAT_MODE", 1);
        f381720e = mVar2;
        m mVar3 = new m("PERMISSION_MODE", 2);
        m mVar4 = new m("LIVE_SQUARE_MODE", 3);
        f381721f = mVar4;
        m mVar5 = new m("FLOAT_CLOSE_MODE", 4);
        f381722g = mVar5;
        m mVar6 = new m("WAIT_TO_FLOAT_MODE", 5);
        f381723h = mVar6;
        m[] mVarArr = {mVar, mVar2, mVar3, mVar4, mVar5, mVar6};
        f381724i = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f381724i.clone();
    }
}
