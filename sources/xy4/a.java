package xy4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f428390e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f428391f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f428392g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f428393h;

    /* renamed from: d, reason: collision with root package name */
    public final int f428394d;

    static {
        a aVar = new a("NORMAL", 0, 1);
        f428390e = aVar;
        a aVar2 = new a("IMAGE_PIC", 1, 2);
        f428391f = aVar2;
        a aVar3 = new a("IMAGE_OCR", 2, 3);
        f428392g = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3, new a("MORE", 3, 4)};
        f428393h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        this.f428394d = i17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f428393h.clone();
    }
}
