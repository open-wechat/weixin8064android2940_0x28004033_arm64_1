package cp0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class j5 extends bp0.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // bp0.f
    public boolean E(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return super.E(view);
    }

    @Override // bp0.f
    public boolean F(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return super.F(view);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dfv, bodyContainerLayout);
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String string = getContext().getString(R.string.f48312ll0);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void u(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
    }
}
