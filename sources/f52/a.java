package f52;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f225979d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f225980e;

    static {
        a aVar = new a("BUBBLE_TIPS_KEY_AUTO_SCROLL", 0);
        f225979d = aVar;
        a[] aVarArr = {aVar};
        f225980e = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f225980e.clone();
    }
}
