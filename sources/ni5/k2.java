package ni5;

/* loaded from: classes14.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f311702d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(n2 n2Var) {
        super(0);
        this.f311702d = n2Var;
    }

    @Override // di5.a
    public Object invoke() throws uj5.z {
        mj5.c cVar;
        String[] strArr;
        String[] strArr2;
        yi5.g gVarA = n2.a(this.f311702d);
        if (gVarA == null || (cVar = gVarA.f437113b) == null || (strArr = cVar.f305643c) == null || (strArr2 = cVar.f305645e) == null) {
            return null;
        }
        oh5.l lVarH = rj5.j.h(strArr, strArr2);
        return new oh5.o((rj5.h) lVarH.f319907d, (nj5.o0) lVarH.f319908e, cVar.f305642b);
    }
}
