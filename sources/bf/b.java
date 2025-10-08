package bf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f14854d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f14855e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f14856f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f14857g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f14858h;

    static {
        b bVar = new b("Idle", 0);
        f14854d = bVar;
        b bVar2 = new b("CastEnabled", 1);
        f14855e = bVar2;
        b bVar3 = new b("CastDeviceSelected", 2);
        f14856f = bVar3;
        b bVar4 = new b("CastStarted", 3);
        f14857g = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f14858h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f14858h.clone();
    }
}
