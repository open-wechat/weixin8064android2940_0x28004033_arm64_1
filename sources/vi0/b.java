package vi0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f381950e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f381951f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f381952g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f381953h;

    /* renamed from: d, reason: collision with root package name */
    public final String f381954d;

    static {
        b bVar = new b("Beauty", 0, "Beauty");
        f381950e = bVar;
        b bVar2 = new b("Makeup", 1, "Makeup");
        f381951f = bVar2;
        b bVar3 = new b("Filter", 2, "Filter");
        f381952g = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f381953h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, String str2) {
        this.f381954d = str2;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f381953h.clone();
    }
}
