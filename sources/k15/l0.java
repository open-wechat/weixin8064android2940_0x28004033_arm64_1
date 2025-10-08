package k15;

import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285679d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(0);
        this.f285679d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f285679d.getIntent().getIntExtra("key_halfscreen_id", 0));
    }
}
