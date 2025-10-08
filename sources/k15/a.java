package k15;

import com.tencent.mm.ui.halfscreen.custom.CircleToSearchDraggableLayout;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CircleToSearchDraggableLayout f285618d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(CircleToSearchDraggableLayout circleToSearchDraggableLayout) {
        super(0);
        this.f285618d = circleToSearchDraggableLayout;
    }

    @Override // di5.a
    public Object invoke() {
        CircleToSearchDraggableLayout circleToSearchDraggableLayout = this.f285618d;
        circleToSearchDraggableLayout.setCurVisiblePercent(1.0f);
        di5.p dragStatusBlock = circleToSearchDraggableLayout.getDragStatusBlock();
        if (dragStatusBlock != null) {
            dragStatusBlock.invoke("STATE_DID_CHANGE_HEIGHT", String.valueOf(circleToSearchDraggableLayout.getCurVisiblePercent()));
        }
        di5.a dragFullScreenListener = circleToSearchDraggableLayout.getDragFullScreenListener();
        if (dragFullScreenListener == null) {
            return null;
        }
        dragFullScreenListener.invoke();
        return oh5.f0.f319900a;
    }
}
