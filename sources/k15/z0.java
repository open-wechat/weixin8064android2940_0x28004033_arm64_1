package k15;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WSHalfScreenDraggableLayout f285715d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout) {
        super(0);
        this.f285715d = wSHalfScreenDraggableLayout;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        ViewGroup.LayoutParams layoutParams;
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285715d;
        if (wSHalfScreenDraggableLayout.f195694n && (view = wSHalfScreenDraggableLayout.f195689f) != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = wSHalfScreenDraggableLayout.getMDialogHeight();
            View view2 = wSHalfScreenDraggableLayout.f195689f;
            if (view2 != null) {
                view2.setLayoutParams(layoutParams);
            }
        }
        return oh5.f0.f319900a;
    }
}
