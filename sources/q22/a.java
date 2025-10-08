package q22;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f332538d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f332539e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f332540f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f332541g;

    static {
        a aVar = new a("None", 0);
        f332538d = aVar;
        a aVar2 = new a("PoiDrawer", 1);
        f332539e = aVar2;
        a aVar3 = new a("HalfScreenDrawer", 2);
        f332540f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f332541g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f332541g.clone();
    }
}
