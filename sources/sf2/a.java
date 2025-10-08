package sf2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f355238d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f355239e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f355240f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f355241g;

    static {
        a aVar = new a("NONE", 0);
        f355238d = aVar;
        a aVar2 = new a("MODIFY", 1);
        f355239e = aVar2;
        a aVar3 = new a("DELETE", 2);
        f355240f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f355241g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f355241g.clone();
    }
}
