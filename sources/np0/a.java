package np0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f313056d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f313057e;

    static {
        a aVar = new a("RECOGNIZE", 0);
        f313056d = aVar;
        a[] aVarArr = {aVar};
        f313057e = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f313057e.clone();
    }
}
