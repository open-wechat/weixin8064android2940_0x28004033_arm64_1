package ge4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f237874d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f237875e;

    /* renamed from: f, reason: collision with root package name */
    public static final p f237876f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ p[] f237877g;

    static {
        p pVar = new p("FAIL", 0);
        f237874d = pVar;
        p pVar2 = new p("CANCEL", 1);
        f237875e = pVar2;
        p pVar3 = new p("SUCCESS", 2);
        f237876f = pVar3;
        p[] pVarArr = {pVar, pVar2, pVar3};
        f237877g = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16) {
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f237877g.clone();
    }
}
