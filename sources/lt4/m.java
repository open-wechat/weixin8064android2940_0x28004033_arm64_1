package lt4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final m f300501d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ m[] f300502e;

    static {
        m mVar = new m("InnerJoin", 0);
        f300501d = mVar;
        m[] mVarArr = {mVar, new m("LeftJoin", 1), new m("RightJoin", 2)};
        f300502e = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f300502e.clone();
    }
}
