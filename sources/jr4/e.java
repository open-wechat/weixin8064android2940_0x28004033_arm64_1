package jr4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e[] f283253d;

    static {
        e[] eVarArr = {new e("MainUI", 0, 0), new e("MvvmAddressUI", 1, 1), new e("FindMoreFriendsUI", 2, 2), new e("MoreTabUI", 3, 3)};
        f283253d = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16, int i17) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f283253d.clone();
    }
}
