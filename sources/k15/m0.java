package k15;

import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285682d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(0);
        this.f285682d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f285682d.getIntent().getBooleanExtra("INTENT_KEY_HALFSCREEN_TRANSPARENT_MASK", false));
    }
}
