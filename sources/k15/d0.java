package k15;

import android.view.View;
import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285631d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(0);
        this.f285631d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = MPWebSearchHomeHalfScreen.L;
        MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f285631d;
        View viewS = mPWebSearchHomeHalfScreen.S();
        viewS.setOutlineProvider(new t55.a(true, true, 0.0f));
        viewS.setClipToOutline(true);
        di5.a aVar = (di5.a) ((oh5.n) mPWebSearchHomeHalfScreen.f195682y).getValue();
        if (aVar != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
