package cj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final c f24250e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f24251f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f24252g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f24253h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f24254i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ c[] f24255m;

    /* renamed from: d, reason: collision with root package name */
    public final String f24256d;

    static {
        c cVar = new c("METHOD_RETURN_TYPE", 0, "METHOD");
        f24250e = cVar;
        c cVar2 = new c("VALUE_PARAMETER", 1, "PARAMETER");
        f24251f = cVar2;
        c cVar3 = new c("FIELD", 2, "FIELD");
        f24252g = cVar3;
        c cVar4 = new c("TYPE_USE", 3, "TYPE_USE");
        f24253h = cVar4;
        c cVar5 = new c("TYPE_PARAMETER_BOUNDS", 4, "TYPE_USE");
        f24254i = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, new c("TYPE_PARAMETER", 5, "TYPE_PARAMETER")};
        f24255m = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16, String str2) {
        this.f24256d = str2;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f24255m.clone();
    }
}
