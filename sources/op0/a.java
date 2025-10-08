package op0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f321267e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f321268f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f321269g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f321270h;

    /* renamed from: d, reason: collision with root package name */
    public final String f321271d;

    static {
        a aVar = new a("ORIGIN_TIMBRE", 0, "OriginTimbre");
        f321267e = aVar;
        a aVar2 = new a("TTS", 1, "publisher_tts_");
        f321268f = aVar2;
        a aVar3 = new a("SPEECH_ENHANCE", 2, "publisher_speech_enhance_");
        f321269g = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f321270h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, String str2) {
        this.f321271d = str2;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f321270h.clone();
    }
}
