package fh1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f229229d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f229230e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f229231f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f229232g;

    static {
        a aVar = new a("None", 0);
        f229229d = aVar;
        a aVar2 = new a("Back", 1);
        f229230e = aVar2;
        a aVar3 = new a("Collapse", 2);
        f229231f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f229232g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f229232g.clone();
    }
}
