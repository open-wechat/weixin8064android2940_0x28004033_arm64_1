package hj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f262277d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f262278e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f262279f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f262280g;

    static {
        c cVar = new c("INFLEXIBLE", 0);
        f262277d = cVar;
        c cVar2 = new c("FLEXIBLE_UPPER_BOUND", 1);
        f262278e = cVar2;
        c cVar3 = new c("FLEXIBLE_LOWER_BOUND", 2);
        f262279f = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f262280g = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f262280g.clone();
    }
}
