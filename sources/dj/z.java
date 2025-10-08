package dj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ z[] f211885d;

    static {
        z[] zVarArr = {new z("GetSuccess", 0, 0), new z("AidNotFound", 1, 1), new z("AdInfoNotFound", 2, 2), new z("FeedBack", 3, 3), new z("Reject", 4, 4), new z("AdsInfoInvalid", 5, 5)};
        f211885d = zVarArr;
        wh5.b.a(zVarArr);
    }

    public z(String str, int i16, int i17) {
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f211885d.clone();
    }
}
