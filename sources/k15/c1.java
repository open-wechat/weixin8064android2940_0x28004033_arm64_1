package k15;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class c1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WSHalfScreenDraggableLayout f285628d;

    public c1(WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout) {
        this.f285628d = wSHalfScreenDraggableLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285628d;
        wSHalfScreenDraggableLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ViewParent parent = wSHalfScreenDraggableLayout.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
        }
        ViewGroup.LayoutParams layoutParams = wSHalfScreenDraggableLayout.getLayoutParams();
        layoutParams.height = wSHalfScreenDraggableLayout.getMDialogHeight();
        wSHalfScreenDraggableLayout.setLayoutParams(layoutParams);
    }
}
