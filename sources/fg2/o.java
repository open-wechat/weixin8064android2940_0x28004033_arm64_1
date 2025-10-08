package fg2;

import com.tencent.mm.sdk.platformtools.m2;
import sf2.f1;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f229137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f229138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f1 f229139f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(di5.p pVar, i0 i0Var, f1 f1Var) {
        super(2);
        this.f229137d = pVar;
        this.f229138e = i0Var;
        this.f229139f = f1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        di5.p pVar = this.f229137d;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        boolean z16 = i0.L;
        m2.j(this.f229138e.t(), "checkAutoPlayByOutside: videoSizeChangeCallback feed=" + this.f229139f + " w=" + iIntValue + " h=" + iIntValue2, null);
        return oh5.f0.f319900a;
    }
}
