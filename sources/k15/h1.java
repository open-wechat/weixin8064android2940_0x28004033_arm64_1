package k15;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WSHalfScreenDraggableLayout f285655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f285656e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout, int i16) {
        super(0);
        this.f285655d = wSHalfScreenDraggableLayout;
        this.f285656e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        di5.a dragFullScreenListener;
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285655d;
        wSHalfScreenDraggableLayout.f195695o = 0;
        ViewGroup.LayoutParams layoutParams = wSHalfScreenDraggableLayout.getLayoutParams();
        int i16 = this.f285656e;
        layoutParams.height = i16;
        wSHalfScreenDraggableLayout.setLayoutParams(layoutParams);
        wSHalfScreenDraggableLayout.requestLayout();
        View view = wSHalfScreenDraggableLayout.f195689f;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.height = i16;
            view.setLayoutParams(layoutParams2);
            view.requestLayout();
        }
        if (Math.abs(i16 - wSHalfScreenDraggableLayout.f195693m) < 5 && (dragFullScreenListener = wSHalfScreenDraggableLayout.getDragFullScreenListener()) != null) {
            dragFullScreenListener.invoke();
        }
        return oh5.f0.f319900a;
    }
}
