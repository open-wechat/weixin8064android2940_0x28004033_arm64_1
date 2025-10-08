package vj5;

/* loaded from: classes14.dex */
public abstract class s {

    /* renamed from: a */
    public static final s f383640a;

    /* renamed from: b */
    public static final s f383641b;

    /* renamed from: c */
    public static final s f383642c;

    static {
        p pVar = new p(null);
        pVar.a(h.f383616d);
        pVar.a(f.f383586d);
        pVar.a(g.f383588d);
        pVar.a(i.f383618d);
        pVar.a(n.f383634d);
        f383640a = pVar.a(k.f383624d);
        pVar.a(l.f383629d);
        f383641b = pVar.a(o.f383635d);
        f383642c = pVar.a(j.f383620d);
        pVar.a(m.f383633d);
    }

    public static /* synthetic */ String r(s sVar, ui5.c cVar, ui5.e eVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i16 & 2) != 0) {
            eVar = null;
        }
        return sVar.q(cVar, eVar);
    }

    public abstract String p(ti5.m mVar);

    public abstract String q(ui5.c cVar, ui5.e eVar);

    public abstract String s(String str, String str2, qi5.o oVar);

    public abstract String t(sj5.e eVar);

    public abstract String u(sj5.g gVar, boolean z16);

    public abstract String v(kk5.o0 o0Var);
}
