package wy4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class m {

    /* renamed from: e, reason: collision with root package name */
    public static final m f418185e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f418186f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f418187g;

    /* renamed from: h, reason: collision with root package name */
    public static final m f418188h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ m[] f418189i;

    /* renamed from: d, reason: collision with root package name */
    public final int f418190d;

    static {
        m mVar = new m("REPLY", 0, 1);
        f418185e = mVar;
        m mVar2 = new m("CLOSE", 1, 2);
        f418186f = mVar2;
        m mVar3 = new m("MARK_UNREAD", 2, 3);
        f418187g = mVar3;
        m mVar4 = new m("ENTER_CHAT", 3, 4);
        f418188h = mVar4;
        m[] mVarArr = {mVar, mVar2, mVar3, mVar4, new m("OTHER", 4, 0)};
        f418189i = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16, int i17) {
        this.f418190d = i17;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f418189i.clone();
    }
}
