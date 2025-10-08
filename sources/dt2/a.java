package dt2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f215958d;

    static {
        a[] aVarArr = {new a("NO_SELECT", 0, 0), new a("SELECTED", 1, 1), new a("SELECTED_NO_ENABLE_CHANGE", 2, 2)};
        f215958d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f215958d.clone();
    }
}
