package u75;

import android.util.Size;

/* loaded from: classes13.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f370856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c4 f370857e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f370858f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(di5.l lVar, c4 c4Var, int i16) {
        super(2);
        this.f370856d = lVar;
        this.f370857e = c4Var;
        this.f370858f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        oh5.l lVar = (oh5.l) this.f370856d.invoke(Long.valueOf(((Number) obj2).longValue()));
        Size size = (Size) lVar.f319907d;
        int iIntValue2 = ((Number) lVar.f319908e).intValue();
        c4 c4Var = this.f370857e;
        u2 u2Var = c4Var.f370887i;
        int i16 = this.f370858f;
        if (u2Var != null) {
            ((n0) u2Var).a(i16, size.getWidth(), size.getHeight(), iIntValue2);
        }
        l85.d dVar = ((e85.e) c4Var.f370882d.f209100i.getValue()).f219807n;
        return Boolean.valueOf(dVar != null ? c4.a(c4Var, i16, dVar, new a3(c4Var, iIntValue, size)) : false);
    }
}
