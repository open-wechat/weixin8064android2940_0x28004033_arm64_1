package ri0;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f346133d;

    /* renamed from: e */
    public final /* synthetic */ vi0.i f346134e;

    /* renamed from: f */
    public final /* synthetic */ int f346135f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(j0 j0Var, vi0.i iVar, int i16) {
        super(0);
        this.f346133d = j0Var;
        this.f346134e = iVar;
        this.f346135f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        x1 x1Var;
        c cVar;
        j1 j1Var = this.f346133d.f346182p;
        if (j1Var != null) {
            vi0.i iVar = this.f346134e;
            int i16 = this.f346135f;
            if (iVar != null && (x1Var = j1Var.I) != null && (cVar = x1Var.f346271c) != null) {
                cVar.c(iVar, i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
