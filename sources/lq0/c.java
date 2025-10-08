package lq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f299247d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f299248e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f299249f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f299250g;

    static {
        c cVar = new c("None", 0);
        f299247d = cVar;
        c cVar2 = new c("Expand", 1);
        f299248e = cVar2;
        c cVar3 = new c("Compress", 2);
        f299249f = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f299250g = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f299250g.clone();
    }
}
