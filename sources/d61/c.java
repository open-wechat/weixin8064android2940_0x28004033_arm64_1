package d61;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f208305d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f208306e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f208307f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f208308g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ c[] f208309h;

    static {
        c cVar = new c("SUCCESS", 0);
        f208305d = cVar;
        c cVar2 = new c("FAIL_SYSTEM_INTERNAL_ERROR", 1);
        f208306e = cVar2;
        c cVar3 = new c("FAIL_ALREADY_STARTED", 2);
        f208307f = cVar3;
        c cVar4 = new c("FAIL_NOT_STARTED", 3);
        f208308g = cVar4;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4};
        f208309h = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f208309h.clone();
    }
}
