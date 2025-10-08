package qb2;

import java.lang.ref.WeakReference;
import wq4.rh2;

/* loaded from: classes.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f334252d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(WeakReference weakReference) {
        super(4);
        this.f334252d = weakReference;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        di5.r rVar;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = (String) obj3;
        rh2 resp = (rh2) obj4;
        kotlin.jvm.internal.o.g(resp, "resp");
        WeakReference weakReference = this.f334252d;
        if (weakReference != null && (rVar = (di5.r) weakReference.get()) != null) {
            rVar.E(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), str, resp);
        }
        return oh5.f0.f319900a;
    }
}
