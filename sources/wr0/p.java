package wr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f416760d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f416761e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p[] f416762f;

    static {
        p pVar = new p("FinderSingle", 0);
        f416760d = pVar;
        p pVar2 = new p("Sns", 1);
        f416761e = pVar2;
        p[] pVarArr = {pVar, pVar2};
        f416762f = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16) {
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f416762f.clone();
    }
}
