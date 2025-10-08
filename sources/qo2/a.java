package qo2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f338381d;

    static {
        a[] aVarArr = {new a("TYPE_CLOSE_DEFAULT", 0, 0), new a("TYPE_CLOSE_ICON", 1, 1), new a("TYPE_CLOSE_KNOW", 2, 2), new a("TYPE_CLOSE_DONT_REMIND", 3, 3), new a("TYPE_GOTO_TEENS", 4, 4), new a("TYPE_CLOSE_OUTSIDE", 5, 5)};
        f338381d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f338381d.clone();
    }
}
