package xm2;

/* loaded from: classes13.dex */
public final class w extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ x f425247d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar) {
        super(2);
        this.f425247d = xVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        xi3.a aVar = this.f425247d.f221623n;
        if (aVar != null) {
            aVar.v(iIntValue, iIntValue2);
        }
        return oh5.f0.f319900a;
    }
}
