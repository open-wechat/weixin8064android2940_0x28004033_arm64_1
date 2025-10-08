package k15;

import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285659d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(0);
        this.f285659d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        Object objA = m45.d.a(this.f285659d.getIntent(), "INTENT_KEY_HALFSCREEN_DRAWER_LISTENER");
        if (objA instanceof w65.d) {
            return (w65.d) objA;
        }
        return null;
    }
}
