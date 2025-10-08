package k15;

import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285710d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(0);
        this.f285710d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        Object objA = m45.d.a(this.f285710d.getIntent(), "INTENT_KEY_HALFSCREEN_VISIBLE_LISTENER");
        if (kotlin.jvm.internal.m0.f(objA, 1)) {
            return (di5.l) objA;
        }
        return null;
    }
}
