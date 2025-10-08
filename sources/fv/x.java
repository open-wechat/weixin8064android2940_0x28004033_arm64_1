package fv;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class x {

    /* renamed from: e, reason: collision with root package name */
    public static final x f233752e;

    /* renamed from: f, reason: collision with root package name */
    public static final x f233753f;

    /* renamed from: g, reason: collision with root package name */
    public static final x f233754g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ x[] f233755h;

    /* renamed from: d, reason: collision with root package name */
    public final String f233756d;

    static {
        x xVar = new x("ResortTypeOnBrandServicePreResort", 0, "preResort");
        f233752e = xVar;
        x xVar2 = new x("ResortTypeOnBrandServiceResortStart", 1, "resortStart");
        f233753f = xVar2;
        x xVar3 = new x("ResortTypeOnBrandServiceResortEnd", 2, "resortEnd");
        f233754g = xVar3;
        x[] xVarArr = {xVar, xVar2, xVar3};
        f233755h = xVarArr;
        wh5.b.a(xVarArr);
    }

    public x(String str, int i16, String str2) {
        this.f233756d = str2;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f233755h.clone();
    }
}
