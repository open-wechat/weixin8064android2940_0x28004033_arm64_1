package lr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f299308d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f299309e;

    static {
        a aVar = new a("AspectRatio9x16", 0);
        f299308d = aVar;
        a[] aVarArr = {aVar, new a("AspectRatio3x4", 1)};
        f299309e = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f299309e.clone();
    }
}
