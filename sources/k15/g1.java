package k15;

import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WSHalfScreenDraggableLayout f285650d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout) {
        super(0);
        this.f285650d = wSHalfScreenDraggableLayout;
    }

    @Override // di5.a
    public Object invoke() {
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285650d;
        di5.p dragStatusBlock = wSHalfScreenDraggableLayout.getDragStatusBlock();
        if (dragStatusBlock == null) {
            return null;
        }
        dragStatusBlock.invoke("onHalfScreenHeightWillChange", WSHalfScreenDraggableLayout.a(wSHalfScreenDraggableLayout));
        return oh5.f0.f319900a;
    }
}
