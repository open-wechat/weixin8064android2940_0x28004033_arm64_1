package cn2;

/* loaded from: classes12.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e f25422d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar) {
        super(1);
        this.f25422d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        e eVar = this.f25422d;
        if (zBooleanValue) {
            ui3.z.p(eVar.f25433e, ui3.y.S, null, 2, null);
        } else {
            ui3.z.p(eVar.f25433e, ui3.y.W, null, 2, null);
            ui3.z.p(eVar.f25433e, ui3.y.T, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
