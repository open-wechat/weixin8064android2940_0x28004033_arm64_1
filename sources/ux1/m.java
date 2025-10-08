package ux1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final m f376750d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f376751e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f376752f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f376753g;

    /* renamed from: h, reason: collision with root package name */
    public static final m f376754h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ m[] f376755i;

    static {
        m mVar = new m("VISIABLE_ON_SCROLL", 0, 0);
        f376750d = mVar;
        m mVar2 = new m("INVISIABLE_ON_SCROLL", 1, 1);
        f376751e = mVar2;
        m mVar3 = new m("VISIABLE_ON_RESUME", 2, 2);
        f376752f = mVar3;
        m mVar4 = new m("INVISIABLE_ON_PAUSE", 3, 3);
        f376753g = mVar4;
        m mVar5 = new m("EVENT_ON_DESTROY", 4, 4);
        f376754h = mVar5;
        m[] mVarArr = {mVar, mVar2, mVar3, mVar4, mVar5};
        f376755i = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16, int i17) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f376755i.clone();
    }
}
