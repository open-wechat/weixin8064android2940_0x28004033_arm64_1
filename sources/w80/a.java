package w80;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f389713e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f389714f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f389715g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f389716h;

    /* renamed from: d, reason: collision with root package name */
    public final int f389717d;

    static {
        a aVar = new a("LONG_PRESS_IMAGE_SCAN_CODE", 0, 1);
        f389713e = aVar;
        a aVar2 = new a("OCR_REPORT_FOR_SCAN_CODE", 1, 2);
        f389714f = aVar2;
        a aVar3 = new a("OCR_FOR_WORD_DETECT", 2, 2);
        f389715g = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f389716h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        this.f389717d = i17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f389716h.clone();
    }
}
