package ti5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final h f364884d;

    /* renamed from: e, reason: collision with root package name */
    public static final h f364885e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f364886f;

    /* renamed from: g, reason: collision with root package name */
    public static final h f364887g;

    /* renamed from: h, reason: collision with root package name */
    public static final h f364888h;

    /* renamed from: i, reason: collision with root package name */
    public static final h f364889i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ h[] f364890m;

    static {
        h hVar = new h("CLASS", 0, "class");
        f364884d = hVar;
        h hVar2 = new h("INTERFACE", 1, "interface");
        f364885e = hVar2;
        h hVar3 = new h("ENUM_CLASS", 2, "enum class");
        f364886f = hVar3;
        h hVar4 = new h("ENUM_ENTRY", 3, null);
        f364887g = hVar4;
        h hVar5 = new h("ANNOTATION_CLASS", 4, "annotation class");
        f364888h = hVar5;
        h hVar6 = new h("OBJECT", 5, "object");
        f364889i = hVar6;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6};
        f364890m = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16, String str2) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f364890m.clone();
    }

    public final boolean h() {
        return this == f364889i || this == f364887g;
    }
}
