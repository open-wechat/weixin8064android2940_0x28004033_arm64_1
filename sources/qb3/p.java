package qb3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f335233d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f335234e;

    /* renamed from: f, reason: collision with root package name */
    public static final p f335235f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ p[] f335236g;

    static {
        p pVar = new p("AfterLoadPage", 0);
        f335233d = pVar;
        p pVar2 = new p("BeforeLoadPage", 1);
        f335234e = pVar2;
        p pVar3 = new p("UIRefresh", 2);
        f335235f = pVar3;
        p[] pVarArr = {pVar, pVar2, pVar3};
        f335236g = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16) {
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f335236g.clone();
    }
}
