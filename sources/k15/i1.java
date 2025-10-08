package k15;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class i1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f285660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WSHalfScreenDraggableLayout f285661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f285662f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f285663g;

    public i1(View view, WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout, int i16, float f16) {
        this.f285660d = view;
        this.f285661e = wSHalfScreenDraggableLayout;
        this.f285662f = i16;
        this.f285663g = f16;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        View view = this.f285660d;
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285661e;
        int top = view.getTop();
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout2 = this.f285661e;
        int mDialogHeight = wSHalfScreenDraggableLayout2.getMDialogHeight();
        int i16 = this.f285662f;
        WSHalfScreenDraggableLayout.e(wSHalfScreenDraggableLayout, top, mDialogHeight - i16, (long) (this.f285663g * 1000), new g1(wSHalfScreenDraggableLayout2), null, new h1(wSHalfScreenDraggableLayout2, i16), 16, null);
    }
}
