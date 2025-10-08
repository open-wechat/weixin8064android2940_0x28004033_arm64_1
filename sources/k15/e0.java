package k15;

import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285634d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(0);
        this.f285634d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f285634d;
        return Float.valueOf(mPWebSearchHomeHalfScreen.T() / mPWebSearchHomeHalfScreen.Y());
    }
}
