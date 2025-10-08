package jr0;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f282692d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(WeakReference weakReference) {
        super(4);
        this.f282692d = weakReference;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        long jLongValue = ((Number) obj4).longValue();
        fr0.e eVar = new fr0.e(iIntValue, iIntValue2, iIntValue3);
        eVar.f232905a = jLongValue;
        zj0.p0 p0Var = (zj0.p0) this.f282692d.get();
        if (p0Var != null) {
            p0Var.d0(eVar);
        }
        return oh5.f0.f319900a;
    }
}
