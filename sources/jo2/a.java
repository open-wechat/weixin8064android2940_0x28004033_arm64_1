package jo2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f281615d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f281616e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f281617f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f281618g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f281619h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ a[] f281620i;

    static {
        a aVar = new a("NONE", 0);
        f281615d = aVar;
        a aVar2 = new a("LEFT_TO_RIGHT", 1);
        f281616e = aVar2;
        a aVar3 = new a("RIGHT_TO_LEFT", 2);
        f281617f = aVar3;
        a aVar4 = new a("TOP_TO_BOTTOM", 3);
        f281618g = aVar4;
        a aVar5 = new a("BOTTOM_TO_TOP", 4);
        f281619h = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        f281620i = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f281620i.clone();
    }
}
