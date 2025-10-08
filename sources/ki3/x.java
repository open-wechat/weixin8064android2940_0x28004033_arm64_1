package ki3;

/* loaded from: classes7.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z f290309d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar) {
        super(1);
        this.f290309d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        z zVar = this.f290309d;
        if (zBooleanValue) {
            ui3.z.p(zVar.f290330e, ui3.y.V, null, 2, null);
        } else {
            ui3.z.p(zVar.f290330e, ui3.y.W, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
