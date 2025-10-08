package t74;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f362035d;

    static {
        a[] aVarArr = {new a("MMLISTEN_BYPNOTIFY_TYPE_SYNC", 0, 1), new a("MMLISTEN_BYPNOTIFY_TYPE_WITHDRAW", 1, 2), new a("MMLISTEN_BYPNOTIFY_TYPE_MEMBERSHIP", 2, 3)};
        f362035d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f362035d.clone();
    }
}
