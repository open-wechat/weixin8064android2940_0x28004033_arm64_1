package fg2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f229120d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var) {
        super(0);
        this.f229120d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f229120d;
        n0Var.getClass();
        Object objInvoke = -1;
        try {
            objInvoke = new j0(n0Var).invoke();
        } catch (Throwable th6) {
            m2.e("NearbyLiveItemOnTouchEventAdapter", "safelyInvoke exception", th6.getMessage());
        }
        Integer numValueOf = Integer.valueOf(((Number) objInvoke).intValue());
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            ah0.v.V(new l0(n0Var, numValueOf.intValue()));
        }
        return oh5.f0.f319900a;
    }
}
