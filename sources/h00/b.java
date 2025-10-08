package h00;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f257189e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f257190f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f257191g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f257192h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f257193i;

    /* renamed from: d, reason: collision with root package name */
    public final int f257194d;

    static {
        b bVar = new b("FILE_DOWNLOAD_FROM_OTHER", 0, 0);
        f257189e = bVar;
        b bVar2 = new b("FILE_DOWNLOAD_FROM_CHAT", 1, 1);
        f257193i = bVar2;
        b bVar3 = new b("FILE_DOWNLOAD_FROM_MID_PAGE", 2, 2);
        f257190f = bVar3;
        b bVar4 = new b("FILE_DOWNLOAD_FROM_PREVIEW_PAGE", 3, 3);
        f257191g = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f257192h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f257194d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f257192h.clone();
    }
}
