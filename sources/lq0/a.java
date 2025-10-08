package lq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f299240d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f299241e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f299242f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f299243g;

    static {
        a aVar = new a("None", 0);
        f299240d = aVar;
        a aVar2 = new a("Head", 1);
        f299241e = aVar2;
        a aVar3 = new a("Tail", 2);
        f299242f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f299243g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f299243g.clone();
    }
}
