package ux1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ n[] f376756d;

    static {
        n[] nVarArr = {new n("LBS", 0, 1000), new n("TOPIC", 1, 1001), new n("POI", 2, 1002), new n("SEARCH", 3, 1004), new n("OTHER_PROFILE", 4, 1006), new n("FAVORITE", 5, 1008)};
        f376756d = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16, int i17) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f376756d.clone();
    }
}
