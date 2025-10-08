package gk5;

/* loaded from: classes14.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b f247934d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(1);
        this.f247934d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.c fqName = (sj5.c) obj;
        kotlin.jvm.internal.o.g(fqName, "fqName");
        b bVar = this.f247934d;
        v vVarD = bVar.d(fqName);
        if (vVarD == null) {
            return null;
        }
        q qVar = bVar.f247940d;
        if (qVar != null) {
            vVarD.u0(qVar);
            return vVarD;
        }
        kotlin.jvm.internal.o.o("components");
        throw null;
    }
}
