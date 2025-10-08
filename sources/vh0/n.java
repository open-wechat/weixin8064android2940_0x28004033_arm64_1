package vh0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ n[] f381725d;

    static {
        n[] nVarArr = {new n("ROLE_DEFAULT", 0), new n("ROLE_APPLY_PK", 1), new n("ROLE_ACCEPT_PK", 2)};
        f381725d = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f381725d.clone();
    }
}
