package jt1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f284116d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f284117e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f284118f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f284119g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f284120h;

    static {
        a aVar = new a("Succeed", 0);
        f284116d = aVar;
        a aVar2 = new a("Failed", 1);
        f284117e = aVar2;
        a aVar3 = new a("Denied", 2);
        f284118f = aVar3;
        a aVar4 = new a("FatalError", 3);
        f284119g = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
        f284120h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f284120h.clone();
    }
}
