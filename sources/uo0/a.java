package uo0;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class a extends bp0.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // bp0.f
    public boolean D() {
        return false;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public ao0.g0 b() {
        return new ao0.f0(false);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dvd, bodyContainerLayout);
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String strB = js4.m.b(getContext(), R.string.lkl);
        kotlin.jvm.internal.o.f(strB, "safeGetString(...)");
        return strB;
    }

    @Override // bp0.f, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public boolean n(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Boolean bool = (Boolean) j("ket_should_intercept_outside_touch_event", Boolean.TRUE);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void s() {
        setResult(Boolean.valueOf(getUserActed$plugin_mj_template_release()));
    }
}
