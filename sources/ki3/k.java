package ki3;

/* loaded from: classes7.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ui3.z f290106d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ui3.z zVar) {
        super(1);
        this.f290106d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ui3.z zVar = this.f290106d;
        if (zBooleanValue) {
            ui3.z.p(zVar, ui3.y.F, null, 2, null);
        } else {
            ui3.z.p(zVar, ui3.y.W, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
