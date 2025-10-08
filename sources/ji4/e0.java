package ji4;

import android.view.View;
import android.widget.HorizontalScrollView;

/* loaded from: classes9.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f280262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f280263e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(View view, j0 j0Var) {
        super(0);
        this.f280262d = view;
        this.f280263e = j0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f280262d;
        int right = view.getRight();
        j0 j0Var = this.f280263e;
        int width = right - j0Var.l().getWidth();
        int left = view.getLeft() - j0Var.l().getScrollX();
        if (j0Var.l().getScrollX() < width || left < 0) {
            HorizontalScrollView horizontalScrollViewL = j0Var.l();
            if (width < 0) {
                width = 0;
            }
            horizontalScrollViewL.smoothScrollTo(width, 0);
        }
        return oh5.f0.f319900a;
    }
}
