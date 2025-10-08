package i80;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class r {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ r[] f268225d;

    static {
        r[] rVarArr = {new r("POPUP", 0), new r("SLIDE", 1), new r("EMPTY_IN_SLIDE_OUT", 2)};
        f268225d = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16) {
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f268225d.clone();
    }
}
