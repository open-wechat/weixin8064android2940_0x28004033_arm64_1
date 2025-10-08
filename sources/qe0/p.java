package qe0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f335925d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f335926e;

    /* renamed from: f, reason: collision with root package name */
    public static final p f335927f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ p[] f335928g;

    static {
        p pVar = new p("ADD", 0);
        f335925d = pVar;
        p pVar2 = new p("REMOVE", 1);
        f335926e = pVar2;
        p pVar3 = new p("CONTENT_EDIT", 2);
        f335927f = pVar3;
        p[] pVarArr = {pVar, pVar2, pVar3};
        f335928g = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16) {
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f335928g.clone();
    }
}
