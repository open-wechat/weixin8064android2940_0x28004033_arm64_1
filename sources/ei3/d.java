package ei3;

import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ e f221615d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(2);
        this.f221615d = eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        xi3.a aVar = this.f221615d.f221623n;
        if (aVar != null) {
            aVar.v(iIntValue, iIntValue2);
        }
        return f0.f319900a;
    }
}
