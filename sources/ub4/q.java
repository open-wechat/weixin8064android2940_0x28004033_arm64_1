package ub4;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f371957d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar) {
        super(1);
        this.f371957d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        r rVar = this.f371957d;
        if (zBooleanValue) {
            ui3.z.p(rVar.f289929d, ui3.y.f373240r2, null, 2, null);
        } else {
            ui3.z.p(rVar.f289929d, ui3.y.f373243s2, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
