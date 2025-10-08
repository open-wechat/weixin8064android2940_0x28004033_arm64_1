package l30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f295458d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f295459e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f295460f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f295461g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f295462h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f295463i;

    /* renamed from: m, reason: collision with root package name */
    public static final c f295464m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ c[] f295465n;

    static {
        c cVar = new c("All", 0);
        f295458d = cVar;
        c cVar2 = new c("Thumb", 1);
        f295459e = cVar2;
        c cVar3 = new c("HdThumb", 2);
        f295460f = cVar3;
        c cVar4 = new c("Mid", 3);
        f295461g = cVar4;
        c cVar5 = new c("Big", 4);
        f295462h = cVar5;
        c cVar6 = new c("MidLive", 5);
        f295463i = cVar6;
        c cVar7 = new c("BigLive", 6);
        f295464m = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        f295465n = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f295465n.clone();
    }
}
