package g9;

import c8.d0;
import t8.q0;

/* loaded from: classes15.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final q0 f236833a;

    /* renamed from: b, reason: collision with root package name */
    public final n f236834b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f236835c;

    /* renamed from: d, reason: collision with root package name */
    public final d0[] f236836d;

    public p(q0 q0Var, n nVar, Object obj, d0[] d0VarArr) {
        this.f236833a = q0Var;
        this.f236834b = nVar;
        this.f236835c = obj;
        this.f236836d = d0VarArr;
    }

    public boolean a(p pVar, int i16) {
        return pVar != null && j9.d0.a(this.f236834b.f236831b[i16], pVar.f236834b.f236831b[i16]) && j9.d0.a(this.f236836d[i16], pVar.f236836d[i16]);
    }
}
