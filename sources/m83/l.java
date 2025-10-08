package m83;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f303470d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar) {
        super(1);
        this.f303470d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b1 thumbUiLayout;
        int iIntValue = ((Number) obj).intValue();
        p pVar = this.f303470d;
        if ((iIntValue >= 0 && iIntValue < pVar.K) && (thumbUiLayout = pVar.getThumbUiLayout()) != null) {
            thumbUiLayout.d(iIntValue);
        }
        return oh5.f0.f319900a;
    }
}
