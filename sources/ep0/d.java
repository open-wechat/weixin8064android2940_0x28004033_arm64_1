package ep0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.crop.CropMaterialTimelineView;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class d extends bp0.f {
    public final oh5.g I;

    /* renamed from: J, reason: collision with root package name */
    public final oh5.g f222583J;
    public final oh5.g K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.I = oh5.h.a(new b(this));
        this.f222583J = oh5.h.a(new c(this));
        this.K = oh5.h.a(new a(this));
    }

    private final TextView getMcEditCropPlayerTime() {
        Object value = ((oh5.n) this.I).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // bp0.f
    public boolean D() {
        return false;
    }

    public final void K(MJTime currentTime) {
        kotlin.jvm.internal.o.g(currentTime, "currentTime");
        getMcEditCropPlayerTime().setText(ao0.v.d((long) currentTime.toMilliseconds()));
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public ao0.g0 b() {
        return new ao0.d0(true);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dvc, bodyContainerLayout);
    }

    public final View getBtnReset$plugin_mj_template_release() {
        Object value = ((oh5.n) this.K).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final CropMaterialTimelineView getTimelineView$plugin_mj_template_release() {
        Object value = ((oh5.n) this.f222583J).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (CropMaterialTimelineView) value;
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String string = getContext().getString(R.string.mtq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
