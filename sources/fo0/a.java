package fo0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f232255e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f232256f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f232257g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f232258h;

    /* renamed from: d, reason: collision with root package name */
    public final String f232259d;

    static {
        a aVar = new a("PCM", 0, "pcm");
        f232255e = aVar;
        a aVar2 = new a("WAV", 1, "wav");
        f232256f = aVar2;
        a aVar3 = new a("SILK", 2, "silk");
        f232257g = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f232258h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, String str2) {
        this.f232259d = str2;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f232258h.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f232259d;
    }
}
