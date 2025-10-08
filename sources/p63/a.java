package p63;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f325272d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f325273e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f325274f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f325275g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f325276h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f325277i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ a[] f325278m;

    static {
        a aVar = new a("IDLE", 0);
        f325272d = aVar;
        a aVar2 = new a("WAITING", 1);
        f325273e = aVar2;
        a aVar3 = new a("PROGRESS", 2);
        f325274f = aVar3;
        a aVar4 = new a("CANCEL", 3);
        f325275g = aVar4;
        a aVar5 = new a("SUCCESS", 4);
        f325276h = aVar5;
        a aVar6 = new a("FAILED", 5);
        f325277i = aVar6;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
        f325278m = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f325278m.clone();
    }
}
