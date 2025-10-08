package cn2;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f25465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vb5.p f25466e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar, vb5.p pVar) {
        super(1);
        this.f25465d = tVar;
        this.f25466e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        vb5.p pVar = this.f25466e;
        return Integer.valueOf(this.f25465d.a(pVar != null ? pVar.getSuit() : 0, iIntValue));
    }
}
