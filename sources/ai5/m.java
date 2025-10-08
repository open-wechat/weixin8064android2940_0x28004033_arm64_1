package ai5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final m f3722d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f3723e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ m[] f3724f;

    static {
        m mVar = new m("TOP_DOWN", 0);
        f3722d = mVar;
        m mVar2 = new m("BOTTOM_UP", 1);
        f3723e = mVar2;
        m[] mVarArr = {mVar, mVar2};
        f3724f = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f3724f.clone();
    }
}
