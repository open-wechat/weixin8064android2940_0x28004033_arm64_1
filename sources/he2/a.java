package he2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f260746d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f260747e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f260748f;

    static {
        a aVar = new a("START", 0);
        f260746d = aVar;
        a aVar2 = new a("REPLACE", 1);
        f260747e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f260748f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f260748f.clone();
    }
}
