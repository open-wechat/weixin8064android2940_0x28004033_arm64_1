package k15;

import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ CircleToSearchHalfScreen f285678d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        super(1);
        this.f285678d = circleToSearchHalfScreen;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        CircleToSearchHalfScreen circleToSearchHalfScreen = this.f285678d;
        circleToSearchHalfScreen.F = fFloatValue;
        w65.d dVarD0 = CircleToSearchHalfScreen.d0(circleToSearchHalfScreen);
        if (dVarD0 != null) {
            dVarD0.a(1.0f - fFloatValue);
        }
        return oh5.f0.f319900a;
    }
}
