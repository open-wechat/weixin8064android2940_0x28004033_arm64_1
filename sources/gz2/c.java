package gz2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final c f257148e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f257149f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f257150g;

    /* renamed from: d, reason: collision with root package name */
    public final int f257151d;

    static {
        c cVar = new c("ACCOUNT_TYPE_NORMAL", 0, 0);
        f257148e = cVar;
        c cVar2 = new c("ACCOUNT_TYPE_KIDS", 1, 1);
        f257149f = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f257150g = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16, int i17) {
        this.f257151d = i17;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f257150g.clone();
    }
}
