package uh5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f373049d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f373050e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f373051f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f373052g;

    static {
        a aVar = new a("COROUTINE_SUSPENDED", 0);
        f373049d = aVar;
        a aVar2 = new a("UNDECIDED", 1);
        f373050e = aVar2;
        a aVar3 = new a("RESUMED", 2);
        f373051f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f373052g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f373052g.clone();
    }
}
