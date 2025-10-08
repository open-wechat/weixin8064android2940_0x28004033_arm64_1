package u81;

import org.json.JSONException;

/* loaded from: classes8.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f371404e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(c1 c1Var, boolean z16) {
        super(2);
        this.f371403d = c1Var;
        this.f371404e = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        t21.h hVar = (t21.h) obj;
        ((Number) obj2).intValue();
        c1 c1Var = this.f371403d;
        if (hVar == null) {
            ((t81.g) c1Var.f371317b).d(false);
            w wVar = c1Var.f371321f;
            if (wVar == null) {
                kotlin.jvm.internal.o.o("selectDeviceBottomSheet");
                throw null;
            }
            wVar.f371430v = null;
            wVar.e();
        } else {
            ((t81.g) c1Var.f371317b).d(true);
            di5.a aVar = c1Var.f371323h;
            if (aVar != null) {
                aVar.invoke();
            }
            k1 k1Var = c1Var.f371320e;
            k1Var.getClass();
            ((gi5.b) k1Var.f371371c).d(k1Var, k1.f371368k[0], hVar);
            c1Var.f371319d = 3;
            if (this.f371404e) {
                zc1.k0.b(new q0(c1Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
