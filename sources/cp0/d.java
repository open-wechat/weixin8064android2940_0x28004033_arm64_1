package cp0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJTextSeekBar;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class d extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l {

    /* renamed from: J, reason: collision with root package name */
    public di5.a f204760J;
    public di5.l K;
    public MJTextSeekBar L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, pq0.r focusedSegmentVM) {
        super(context, focusedSegmentVM);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(focusedSegmentVM, "focusedSegmentVM");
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
        ad.b(context).inflate(R.layout.dfq, bodyContainerLayout);
    }

    public final di5.a getOnFirstAttached() {
        return this.f204760J;
    }

    public final di5.l getOnVolumeChanged() {
        return this.K;
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String string = getContext().getString(R.string.lkx);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void setOnFirstAttached(di5.a aVar) {
        this.f204760J = aVar;
    }

    public final void setOnVolumeChanged(di5.l lVar) {
        this.K = lVar;
    }

    public final void setVolume(float f16) {
        MJTextSeekBar mJTextSeekBar = this.L;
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
        MJTextSeekBar mJTextSeekBar = (MJTextSeekBar) viewFindViewById;
        this.L = mJTextSeekBar;
        mJTextSeekBar.setOnIconClickListener(new a(this));
        MJTextSeekBar mJTextSeekBar2 = this.L;
        if (mJTextSeekBar2 == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        mJTextSeekBar2.setGetIconByValue(new b(this));
        MJTextSeekBar mJTextSeekBar3 = this.L;
        if (mJTextSeekBar3 == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        mJTextSeekBar3.setOnSeekBarChangeListener(new c(this));
        di5.a aVar = this.f204760J;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
