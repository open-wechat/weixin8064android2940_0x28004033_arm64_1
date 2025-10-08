package k15;

import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;
import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(1);
        this.f285694d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f285694d;
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = mPWebSearchHomeHalfScreen.D;
        if (wSHalfScreenDraggableLayout != null) {
            wSHalfScreenDraggableLayout.setDragFinishInterceptor(new q0(mPWebSearchHomeHalfScreen));
        }
        return oh5.f0.f319900a;
    }
}
