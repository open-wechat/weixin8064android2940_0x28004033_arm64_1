package o44;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final m f316497d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f316498e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ m[] f316499f;

    static {
        m mVar = new m("Success", 0);
        f316497d = mVar;
        m mVar2 = new m("Cancel", 1);
        f316498e = mVar2;
        m[] mVarArr = {mVar, mVar2};
        f316499f = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f316499f.clone();
    }
}
