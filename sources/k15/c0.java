package k15;

import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285627d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(1);
        this.f285627d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f285627d;
        mPWebSearchHomeHalfScreen.E = fFloatValue;
        w65.d dVarD0 = MPWebSearchHomeHalfScreen.d0(mPWebSearchHomeHalfScreen);
        if (dVarD0 != null) {
            dVarD0.a(1.0f - fFloatValue);
        }
        return oh5.f0.f319900a;
    }
}
