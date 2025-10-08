package m42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l[] f302355d;

    static {
        l[] lVarArr = {new l("SWITCH_ON", 0, 1), new l("SWITCH_OFF", 1, -1)};
        f302355d = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, int i17) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f302355d.clone();
    }
}
