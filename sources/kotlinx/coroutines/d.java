package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class d extends n {

    /* renamed from: d */
    public final c[] f292818d;

    public d(e eVar, c[] cVarArr) {
        this.f292818d = cVarArr;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th6) {
        d();
    }

    public final void d() {
        for (c cVar : this.f292818d) {
            r1 r1Var = cVar.f292800i;
            if (r1Var == null) {
                kotlin.jvm.internal.o.o("handle");
                throw null;
            }
            r1Var.dispose();
        }
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d();
        return oh5.f0.f319900a;
    }

    public String toString() {
        return "DisposeHandlersOnCancel[" + this.f292818d + ']';
    }
}
