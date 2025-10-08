package kq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f293543d;

    static {
        a[] aVarArr = {new a("BatchClippingTimeRangeToOrigin", 0, "BatchClippingTimeRangeToOrigin"), new a("BatchClippingTimeRangeTo1s", 1, "BatchClippingTimeRangeTo1s"), new a("BatchClippingTimeRangeTo3s", 2, "BatchClippingTimeRangeTo3s")};
        f293543d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, String str2) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f293543d.clone();
    }
}
