package pl3;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f328302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(1);
        this.f328302d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        return new f0(iIntValue, (c) this.f328302d.f328309d.get(iIntValue));
    }
}
