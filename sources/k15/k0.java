package k15;

import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285676d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(0);
        this.f285676d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        Object objA = m45.d.a(this.f285676d.getIntent(), "INTENT_KEY_HALFSCREEN_FULLSCREEN_LISTENER");
        if (kotlin.jvm.internal.m0.f(objA, 0)) {
            return (di5.a) objA;
        }
        return null;
    }
}
