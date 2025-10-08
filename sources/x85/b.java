package x85;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f421535d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f421536e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f421537f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f421538g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f421539h;

    static {
        b bVar = new b("SlideUpward", 0);
        f421535d = bVar;
        b bVar2 = new b("Accepted", 1);
        f421536e = bVar2;
        b bVar3 = new b("Hangup", 2);
        f421537f = bVar3;
        b bVar4 = new b("ClickForFullScreen", 3);
        f421538g = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f421539h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f421539h.clone();
    }
}
