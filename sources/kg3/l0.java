package kg3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l0[] f289294d;

    static {
        l0[] l0VarArr = {new l0("NoFeature", 0, 0), new l0("FeatureCollapse", 1, 1), new l0("FeatureExpand", 2, 2)};
        f289294d = l0VarArr;
        wh5.b.a(l0VarArr);
    }

    public l0(String str, int i16, int i17) {
    }

    public static l0 valueOf(String str) {
        return (l0) Enum.valueOf(l0.class, str);
    }

    public static l0[] values() {
        return (l0[]) f289294d.clone();
    }
}
