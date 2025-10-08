package wa2;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ w f390175d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(w wVar) {
        super(2);
        this.f390175d = wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        w wVar = this.f390175d;
        if (iIntValue != 2) {
            aj0.c cVar = wVar.f390193g;
            if (cVar != null) {
                aj0.c.e(cVar, aj0.b.f3772j4, null, 2, null);
            }
        } else if (iIntValue2 == 3) {
            aj0.c cVar2 = wVar.f390193g;
            if (cVar2 != null) {
                aj0.c.e(cVar2, aj0.b.f3821u3, null, 2, null);
            }
        } else {
            aj0.c cVar3 = wVar.f390193g;
            if (cVar3 != null) {
                aj0.c.e(cVar3, aj0.b.f3816t3, null, 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
