package cp0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.wheel_picker.HorizontalScaleWheelPicker;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class a7 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l {

    /* renamed from: J, reason: collision with root package name */
    public di5.a f204728J;
    public di5.a K;
    public di5.a L;
    public di5.a M;
    public di5.a N;
    public di5.a P;
    public di5.a Q;
    public View R;
    public View S;
    public final oh5.g T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(Context context, pq0.r focusedSegmentVM) {
        super(context, focusedSegmentVM);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(focusedSegmentVM, "focusedSegmentVM");
        this.T = oh5.h.a(new z6(this));
    }

    private final HorizontalScaleWheelPicker getSpeedPicker() {
        Object value = ((oh5.n) this.T).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (HorizontalScaleWheelPicker) value;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.f45297dg3, bodyContainerLayout);
    }

    public final double getCurrentSpeed() {
        return (getSpeedPicker().getCurrentSpeed() != null ? r0.intValue() : 100) / 100.0d;
    }

    public final di5.a getOnApplyToAllButtonClicked() {
        return this.f204728J;
    }

    public final di5.a getOnAttached() {
        return this.M;
    }

    public final di5.a getOnClosed() {
        return this.P;
    }

    public final di5.a getOnFirstAttached() {
        return this.L;
    }

    public final di5.a getOnOpened() {
        return this.N;
    }

    public final di5.a getOnResetButtonClicked() {
        return this.K;
    }

    public final di5.a getOnSpeedChanged() {
        return this.Q;
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String string = getContext().getString(R.string.llb);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        super.p();
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.b(this, this.R, null);
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.b(this, this.S, null);
        di5.a aVar = this.M;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void s() {
        di5.a aVar = this.P;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void setOnApplyToAllButtonClicked(di5.a aVar) {
        this.f204728J = aVar;
    }

    public final void setOnAttached(di5.a aVar) {
        this.M = aVar;
    }

    public final void setOnClosed(di5.a aVar) {
        this.P = aVar;
    }

    public final void setOnFirstAttached(di5.a aVar) {
        this.L = aVar;
    }

    public final void setOnOpened(di5.a aVar) {
        this.N = aVar;
    }

    public final void setOnResetButtonClicked(di5.a aVar) {
        this.K = aVar;
    }

    public final void setOnSpeedChanged(di5.a aVar) {
        this.Q = aVar;
    }

    public final void setSpeed(double d16) {
        getSpeedPicker().setSpeed(d16);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void u(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        this.R = findViewById(R.id.q3i);
        this.S = findViewById(R.id.q3o);
        View view = this.R;
        if (view != null) {
            view.setOnClickListener(new w6(this));
        }
        View view2 = this.S;
        if (view2 != null) {
            view2.setOnClickListener(new x6(this));
        }
        wq0.c cVar = new wq0.c(0, 1, null);
        HorizontalScaleWheelPicker speedPicker = getSpeedPicker();
        speedPicker.getClass();
        speedPicker.Q = cVar;
        int i16 = cVar.f394268a;
        if (i16 != -1) {
            speedPicker.f65401n = i16 - 1;
            speedPicker.f65400m = 0;
        }
        speedPicker.f65402o = i16 - 1;
        speedPicker.f65403p = 25;
        speedPicker.c();
        speedPicker.invalidate();
        speedPicker.requestLayout();
        HorizontalScaleWheelPicker speedPicker2 = getSpeedPicker();
        speedPicker2.f65394d = 5;
        speedPicker2.f65395e = 10;
        getSpeedPicker().setOnScrollListener(new y6(this));
        di5.a aVar = this.L;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void x() {
        di5.a aVar = this.N;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
