package r44;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f341962d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f341963e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f341964f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f341965g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f341966h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ a[] f341967i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f341968m;

    static {
        a aVar = new a("SELF_STATUS", 0);
        f341962d = aVar;
        a aVar2 = new a("FRIENDS_STATUS", 1);
        f341963e = aVar2;
        a aVar3 = new a("SELF_LIKE", 2);
        f341964f = aVar3;
        a aVar4 = new a("FRIENDS_LIKE", 3);
        f341965g = aVar4;
        a aVar5 = new a("FRIENDS_COMMENT", 4);
        f341966h = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        f341967i = aVarArr;
        f341968m = wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f341967i.clone();
    }
}
