package ki3;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f290141d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(1);
        this.f290141d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        p pVar = this.f290141d;
        if (zBooleanValue) {
            ui3.z.p(pVar.f290172d, ui3.y.G, null, 2, null);
        } else {
            ui3.z.p(pVar.f290172d, ui3.y.W, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
