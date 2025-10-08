package ia4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final m f268988d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f268989e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f268990f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ m[] f268991g;

    static {
        m mVar = new m("INPUT_NONE", 0);
        f268988d = mVar;
        m mVar2 = new m("INPUT_EMOJI", 1);
        f268989e = mVar2;
        m mVar3 = new m("INPUT_KEYBOARD", 2);
        f268990f = mVar3;
        m[] mVarArr = {mVar, mVar2, mVar3};
        f268991g = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f268991g.clone();
    }
}
