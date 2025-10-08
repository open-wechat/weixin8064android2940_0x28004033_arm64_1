package cn2;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f25467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vb5.p f25468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar, vb5.p pVar) {
        super(1);
        this.f25467d = tVar;
        this.f25468e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        vb5.p pVar = this.f25468e;
        return Integer.valueOf(this.f25467d.c(pVar != null ? pVar.getSuit() : 0, iIntValue));
    }
}
