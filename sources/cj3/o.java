package cj3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f24217d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f24218e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f24219f;

    /* renamed from: g, reason: collision with root package name */
    public static final o f24220g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o[] f24221h;

    static {
        o oVar = new o("CIRCLE", 0);
        f24217d = oVar;
        o oVar2 = new o("RECT_ADJUST", 1);
        f24218e = oVar2;
        o oVar3 = new o("RECT_HARD", 2);
        f24219f = oVar3;
        o oVar4 = new o("RECT_LINE_HARD", 3);
        f24220g = oVar4;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4};
        f24221h = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f24221h.clone();
    }
}
