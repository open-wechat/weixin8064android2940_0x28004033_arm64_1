package k15;

import com.tencent.mm.ui.halfscreen.custom.CircleToSearchDraggableLayout;
import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f285707d;

    /* renamed from: e */
    public final /* synthetic */ CircleToSearchHalfScreen f285708e;

    /* renamed from: f */
    public final /* synthetic */ VASActivity f285709f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(kotlin.jvm.internal.c0 c0Var, CircleToSearchHalfScreen circleToSearchHalfScreen, VASActivity vASActivity) {
        super(0);
        this.f285707d = c0Var;
        this.f285708e = circleToSearchHalfScreen;
        this.f285709f = vASActivity;
    }

    @Override // di5.a
    public Object invoke() {
        kotlin.jvm.internal.c0 c0Var = this.f285707d;
        if (c0Var.f292771d) {
            c0Var.f292771d = false;
            CircleToSearchDraggableLayout circleToSearchDraggableLayout = this.f285708e.E;
            if (circleToSearchDraggableLayout != null) {
                circleToSearchDraggableLayout.b(0.0f, 0.2f, new w(this.f285709f));
            }
        }
        return Boolean.TRUE;
    }
}
