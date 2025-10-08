package k15;

import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285670d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(0);
        this.f285670d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f285670d.getIntent().getBooleanExtra("INTENT_KEY_HALFSCREEN_ENABLE_DRAG", false));
    }
}
