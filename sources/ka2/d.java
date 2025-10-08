package ka2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import oh5.f0;
import x52.nl;

/* loaded from: classes3.dex */
public final class d implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f287946d;

    public d(w wVar) {
        this.f287946d = wVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        boolean zC;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        w wVar = this.f287946d;
        wVar.getClass();
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.f420565u2).getValue()).p()).intValue() == 0) {
            zC = true;
        } else {
            zC = wVar.v1().c();
            m2.j("FinderLiveMicCoverPlugin", "isEnablePkBarClick: " + zC, null);
        }
        if (zC) {
            m2.j("FinderLiveMicCoverPlugin", "pk bar clicked, is red team " + zBooleanValue, null);
            ((y92.w) ((oh5.n) wVar.f288000w).getValue()).x(zBooleanValue ? qa2.k.f334070d : qa2.k.f334071e, null);
        }
        return f0.f319900a;
    }
}
