package w31;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final b f388741e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f388742f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f388743g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f388744h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f388745i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ c[] f388746m;

    /* renamed from: d, reason: collision with root package name */
    public final int f388747d;

    static {
        c cVar = new c("PROVINCE", 0, 1);
        f388742f = cVar;
        c cVar2 = new c("CITY", 1, 2);
        f388743g = cVar2;
        c cVar3 = new c("REGION", 2, 3);
        f388744h = cVar3;
        c cVar4 = new c("DISTRICT", 3, 4);
        f388745i = cVar4;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4};
        f388746m = cVarArr;
        wh5.b.a(cVarArr);
        f388741e = new b(null);
    }

    public c(String str, int i16, int i17) {
        this.f388747d = i17;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f388746m.clone();
    }
}
