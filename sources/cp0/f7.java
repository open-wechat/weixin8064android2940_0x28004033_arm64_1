package cp0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJTextSeekBar;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class f7 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l {

    /* renamed from: J, reason: collision with root package name */
    public di5.a f204812J;
    public di5.p K;
    public di5.a L;
    public di5.a M;
    public View N;
    public MJTextSeekBar P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(Context context, pq0.r focusedSegmentVM) {
        super(context, focusedSegmentVM);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(focusedSegmentVM, "focusedSegmentVM");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dfr, bodyContainerLayout);
    }

    public final di5.a getOnApplyToAllButtonClicked() {
        return this.M;
    }

    public final di5.a getOnAttached() {
        return this.f204812J;
    }

    public final di5.a getOnMuteIconClicked() {
        return this.L;
    }

    public final di5.p getOnVolumeChanged() {
        return this.K;
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String string = getContext().getString(R.string.lky);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        super.p();
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.b(this, this.N, null);
        di5.a aVar = this.f204812J;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void setIsMuted(boolean z16) {
        float value;
        if (z16) {
            value = 0.0f;
        } else {
            if (this.P == null) {
                kotlin.jvm.internal.o.o("seekBar");
                throw null;
            }
            value = r4.getValue() / 100.0f;
        }
        MJTextSeekBar mJTextSeekBar = this.P;
        if (mJTextSeekBar != null) {
            mJTextSeekBar.A(value);
        } else {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
    }

    public final void setOnApplyToAllButtonClicked(di5.a aVar) {
        this.M = aVar;
    }

    public final void setOnAttached(di5.a aVar) {
        this.f204812J = aVar;
    }

    public final void setOnMuteIconClicked(di5.a aVar) {
        this.L = aVar;
    }

    public final void setOnVolumeChanged(di5.p pVar) {
        this.K = pVar;
    }

    public final void setVolume(float f16) {
        MJTextSeekBar mJTextSeekBar = this.P;
        if (mJTextSeekBar != null) {
            mJTextSeekBar.setValue(f16);
        } else {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void u(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        View viewFindViewById = findViewById(R.id.qby);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.P = (MJTextSeekBar) viewFindViewById;
        this.N = findViewById(R.id.q3i);
        MJTextSeekBar mJTextSeekBar = this.P;
        if (mJTextSeekBar == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        mJTextSeekBar.setOnIconClickListener(new b7(this));
        MJTextSeekBar mJTextSeekBar2 = this.P;
        if (mJTextSeekBar2 == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        mJTextSeekBar2.setGetIconByValue(new c7(this));
        MJTextSeekBar mJTextSeekBar3 = this.P;
        if (mJTextSeekBar3 == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        mJTextSeekBar3.setOnSeekBarChangeListener(new d7(this));
        View view = this.N;
        if (view != null) {
            view.setOnClickListener(new e7(this));
        }
    }
}
