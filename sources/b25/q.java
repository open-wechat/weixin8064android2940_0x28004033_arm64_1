package b25;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f11422d;

    /* renamed from: e */
    public final /* synthetic */ String f11423e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, String str) {
        super(1);
        this.f11422d = tVar;
        this.f11423e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        String str = this.f11423e;
        t tVar = this.f11422d;
        if (iIntValue == 0) {
            tVar.B.add(str);
        } else {
            tVar.B.remove(str);
        }
        return oh5.f0.f319900a;
    }
}
