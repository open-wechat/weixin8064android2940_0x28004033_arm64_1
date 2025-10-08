package vo0;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import ao0.c0;
import ao0.g0;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.ui.ad;
import js4.m;
import kotlin.jvm.internal.o;
import so0.i;

/* loaded from: classes6.dex */
public final class a extends BaseComposingPanel {
    public final i A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context, null, 0, 6, null);
        o.g(context, "context");
        this.A = new i();
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public g0 b() {
        return new c0(false, 1, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        o.g(context, "context");
        o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dfx, bodyContainerLayout);
    }

    public final i getPanelAnimation() {
        return this.A;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public Drawable getPanelBackground() {
        return new ColorDrawable(m.a(getContext()).getColor(R.color.acy, null));
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public boolean n(MotionEvent event) {
        o.g(event, "event");
        return true;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        float panelHeight = getPanelHeight();
        i iVar = this.A;
        iVar.f357664a = panelHeight;
        setPanelAnimation(iVar);
    }
}
