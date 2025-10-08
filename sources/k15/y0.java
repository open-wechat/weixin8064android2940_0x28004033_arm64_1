package k15;

import android.view.ViewGroup;
import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WSHalfScreenDraggableLayout f285712d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout) {
        super(0);
        this.f285712d = wSHalfScreenDraggableLayout;
    }

    @Override // di5.a
    public Object invoke() {
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285712d;
        wSHalfScreenDraggableLayout.f195695o = 0;
        ViewGroup.LayoutParams layoutParams = wSHalfScreenDraggableLayout.getLayoutParams();
        layoutParams.height = wSHalfScreenDraggableLayout.f195693m;
        wSHalfScreenDraggableLayout.setLayoutParams(layoutParams);
        wSHalfScreenDraggableLayout.requestLayout();
        di5.a dragFullScreenListener = wSHalfScreenDraggableLayout.getDragFullScreenListener();
        if (dragFullScreenListener != null) {
            dragFullScreenListener.invoke();
        }
        wSHalfScreenDraggableLayout.f195694n = false;
        return null;
    }
}
