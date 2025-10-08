package k15;

import com.tencent.mm.ui.halfscreen.custom.CircleToSearchDraggableLayout;

/* loaded from: classes9.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CircleToSearchDraggableLayout f285646d;

    /* renamed from: e */
    public final /* synthetic */ float f285647e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f285648f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(CircleToSearchDraggableLayout circleToSearchDraggableLayout, float f16, di5.a aVar) {
        super(0);
        this.f285646d = circleToSearchDraggableLayout;
        this.f285647e = f16;
        this.f285648f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        CircleToSearchDraggableLayout circleToSearchDraggableLayout = this.f285646d;
        circleToSearchDraggableLayout.setCurVisiblePercent(this.f285647e);
        di5.p dragStatusBlock = circleToSearchDraggableLayout.getDragStatusBlock();
        if (dragStatusBlock != null) {
            dragStatusBlock.invoke("STATE_DID_CHANGE_HEIGHT", String.valueOf(circleToSearchDraggableLayout.getCurVisiblePercent()));
        }
        di5.a aVar = this.f285648f;
        if (aVar == null) {
            return null;
        }
        aVar.invoke();
        return oh5.f0.f319900a;
    }
}
