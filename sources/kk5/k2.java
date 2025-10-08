package kk5;

/* loaded from: classes14.dex */
public final class k2 {

    /* renamed from: a, reason: collision with root package name */
    public final b0 f291175a;

    /* renamed from: b, reason: collision with root package name */
    public final g2 f291176b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f291177c;

    /* renamed from: d, reason: collision with root package name */
    public final jk5.v f291178d;

    public k2(b0 projectionComputer, g2 options, int i16, kotlin.jvm.internal.i iVar) {
        options = (i16 & 2) != 0 ? new g2(false, false) : options;
        kotlin.jvm.internal.o.g(projectionComputer, "projectionComputer");
        kotlin.jvm.internal.o.g(options, "options");
        this.f291175a = projectionComputer;
        this.f291176b = options;
        jk5.u uVar = new jk5.u("Type parameter upper bound erasure results");
        this.f291177c = oh5.h.a(new i2(this));
        this.f291178d = uVar.c(new j2(this));
    }

    public final o0 a(c0 c0Var) {
        o0 o0VarL;
        z0 z0Var = ((hj5.a) c0Var).f262276f;
        return (z0Var == null || (o0VarL = ok5.c.l(z0Var)) == null) ? (mk5.j) ((oh5.n) this.f291177c).getValue() : o0VarL;
    }

    public final o0 b(ti5.e2 typeParameter, c0 typeAttr) throws Throwable {
        kotlin.jvm.internal.o.g(typeParameter, "typeParameter");
        kotlin.jvm.internal.o.g(typeAttr, "typeAttr");
        Object objInvoke = ((jk5.r) this.f291178d).invoke(new h2(typeParameter, typeAttr));
        kotlin.jvm.internal.o.f(objInvoke, "invoke(...)");
        return (o0) objInvoke;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Set c(kk5.v2 r19, java.util.List r20, kk5.c0 r21) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kk5.k2.c(kk5.v2, java.util.List, kk5.c0):java.util.Set");
    }
}
