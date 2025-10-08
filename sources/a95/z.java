package a95;

import android.util.Size;

/* loaded from: classes13.dex */
public final class z extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f1976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f1977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1978f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(di5.l lVar, a1 a1Var, int i16) {
        super(2);
        this.f1976d = lVar;
        this.f1977e = a1Var;
        this.f1978f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        oh5.l lVar = (oh5.l) this.f1976d.invoke(Long.valueOf(((Number) obj2).longValue()));
        Size size = (Size) lVar.f319907d;
        int iIntValue2 = ((Number) lVar.f319908e).intValue();
        a1 a1Var = this.f1977e;
        s sVar = a1Var.f1818h;
        int i16 = this.f1978f;
        if (sVar != null) {
            ((l) sVar).a(i16, size.getWidth(), size.getHeight(), iIntValue2);
        }
        m95.d dVar = ((h95.e) a1Var.f1814d.f236926i.getValue()).f260209n;
        return Boolean.valueOf(dVar != null ? a1.a(a1Var, i16, dVar, new y(a1Var, iIntValue, size)) : false);
    }
}
