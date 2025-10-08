package cj3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ m[] f24216d;

    static {
        m[] mVarArr = {new m("TOP_LEFT", 0, 0), new m("TOP_RIGHT", 1, 1), new m("BOTTOM_LEFT", 2, 2), new m("BOTTOM_RIGHT", 3, 3), new m("TOP_LEFT_OUT", 4, 4), new m("TOP_RIGHT_OUT", 5, 5), new m("BOTTOM_LEFT_OUT", 6, 6), new m("BOTTOM_RIGHT_OUT", 7, 7)};
        f24216d = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16, int i17) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f24216d.clone();
    }
}
