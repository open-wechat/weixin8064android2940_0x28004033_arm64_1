package cp0;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJWaveformView;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class f extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l {

    /* renamed from: J, reason: collision with root package name */
    public TextView f204789J;
    public TextView K;
    public MJWaveformView L;
    public MJTimeRange M;
    public MJTime N;
    public MJTime P;
    public boolean Q;
    public final int R;
    public final int S;
    public di5.a T;
    public di5.l U;
    public di5.l V;
    public di5.a W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, pq0.r focusedSegmentVM) {
        super(context, focusedSegmentVM);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(focusedSegmentVM, "focusedSegmentVM");
        MJTime ZeroTime = MJTime.ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        this.N = ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        this.P = ZeroTime;
        this.R = js4.m.a(context).getColor(R.color.ac9, null);
        this.S = js4.m.a(context).getColor(R.color.f36235ad2, null);
    }

    public static final void K(f fVar, float f16) {
        fVar.getClass();
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(f16);
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        fVar.N = mJTimeFromSeconds;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dft, bodyContainerLayout);
    }

    public final di5.a getOnFirstAttached() {
        return this.T;
    }

    public final di5.l getOnMusicStartInMediaChanged() {
        return this.V;
    }

    public final di5.l getOnPlayingProgressChanged() {
        return this.U;
    }

    public final di5.a getOnUserTouch() {
        return this.W;
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String string = getContext().getString(R.string.f48312ll0);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void setCurrentTime(MJTime time) {
        kotlin.jvm.internal.o.g(time, "time");
        MJTimeRange mJTimeRange = this.M;
        if (mJTimeRange == null) {
            return;
        }
        if (mJTimeRange == null) {
            kotlin.jvm.internal.o.o("presentationTimeRange");
            throw null;
        }
        MJTime mJTimeAdd = time.sub(mJTimeRange.getStartTime()).add(this.N);
        long milliseconds = (long) this.P.toMilliseconds();
        long milliseconds2 = (long) mJTimeAdd.toMilliseconds();
        String strD = ao0.v.d(milliseconds);
        String strD2 = ao0.v.d(milliseconds2);
        String str = strD2 + " / " + strD;
        TextView textView = this.f204789J;
        if (textView == null) {
            kotlin.jvm.internal.o.o("startTimeTv");
            throw null;
        }
        int length = strD2.length();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(this.R), 0, length, 18);
        spannableString.setSpan(new ForegroundColorSpan(this.S), length, str.length(), 18);
        textView.setText(spannableString);
        if (this.Q) {
            return;
        }
        if (time instanceof ao0.w ? ao0.v.c(time, 2L) : false) {
            return;
        }
        MJWaveformView mJWaveformView = this.L;
        if (mJWaveformView != null) {
            mJWaveformView.setVideoPosition((long) mJTimeAdd.sub(this.N).toMilliseconds());
        } else {
            kotlin.jvm.internal.o.o("wave");
            throw null;
        }
    }

    public final void setMusicFullDuration(MJTime duration) {
        kotlin.jvm.internal.o.g(duration, "duration");
        this.P = duration;
        String strD = ao0.v.d((long) duration.toMilliseconds());
        String str = ao0.v.d(0L) + " / " + strD;
        TextView textView = this.f204789J;
        if (textView != null) {
            textView.setText(str);
        } else {
            kotlin.jvm.internal.o.o("startTimeTv");
            throw null;
        }
    }

    public final void setOnFirstAttached(di5.a aVar) {
        this.T = aVar;
    }

    public final void setOnMusicStartInMediaChanged(di5.l lVar) {
        this.V = lVar;
    }

    public final void setOnPlayingProgressChanged(di5.l lVar) {
        this.U = lVar;
    }

    public final void setOnUserTouch(di5.a aVar) {
        this.W = aVar;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void u(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        View viewFindViewById = findViewById(R.id.q3v);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f204789J = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.qah);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.K = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.qc_);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        MJWaveformView mJWaveformView = (MJWaveformView) viewFindViewById3;
        this.L = mJWaveformView;
        mJWaveformView.setListener(new e(this));
        di5.a aVar = this.T;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
