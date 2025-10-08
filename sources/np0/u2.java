package np0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJTextSeekBar;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class u2 extends bp0.f {
    public di5.l I;

    /* renamed from: J, reason: collision with root package name */
    public di5.l f313225J;
    public di5.l K;
    public di5.a L;
    public di5.l M;
    public MJTextSeekBar N;
    public MJTextSeekBar P;
    public MJTextSeekBar Q;
    public TextView R;
    public TextView S;
    public View T;
    public TextView U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static final void K(u2 u2Var, boolean z16) {
        if (!z16) {
            u2Var.getClass();
            return;
        }
        di5.l lVar = u2Var.M;
        if (lVar != null) {
        }
        u2Var.M(false);
    }

    public final void L(float f16, Float f17, Float f18) {
        MJTextSeekBar mJTextSeekBar = this.N;
        if (mJTextSeekBar == null || this.Q == null || this.P == null) {
            return;
        }
        if (mJTextSeekBar == null) {
            kotlin.jvm.internal.o.o("narrationVolumeSeekBar");
            throw null;
        }
        float f19 = 100;
        mJTextSeekBar.setValue(f16 * f19);
        if (f17 == null) {
            TextView textView = this.R;
            if (textView == null) {
                kotlin.jvm.internal.o.o("ostText");
                throw null;
            }
            textView.setVisibility(8);
            MJTextSeekBar mJTextSeekBar2 = this.P;
            if (mJTextSeekBar2 == null) {
                kotlin.jvm.internal.o.o("ostVolumeSeekBar");
                throw null;
            }
            mJTextSeekBar2.setVisibility(8);
        } else {
            TextView textView2 = this.R;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("ostText");
                throw null;
            }
            textView2.setVisibility(0);
            MJTextSeekBar mJTextSeekBar3 = this.P;
            if (mJTextSeekBar3 == null) {
                kotlin.jvm.internal.o.o("ostVolumeSeekBar");
                throw null;
            }
            mJTextSeekBar3.setValue(f17.floatValue() * f19);
            MJTextSeekBar mJTextSeekBar4 = this.P;
            if (mJTextSeekBar4 == null) {
                kotlin.jvm.internal.o.o("ostVolumeSeekBar");
                throw null;
            }
            mJTextSeekBar4.setVisibility(0);
        }
        if (f18 == null) {
            TextView textView3 = this.S;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("musicText");
                throw null;
            }
            textView3.setVisibility(8);
            MJTextSeekBar mJTextSeekBar5 = this.Q;
            if (mJTextSeekBar5 != null) {
                mJTextSeekBar5.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("musicVolumeSeekBar");
                throw null;
            }
        }
        MJTextSeekBar mJTextSeekBar6 = this.Q;
        if (mJTextSeekBar6 == null) {
            kotlin.jvm.internal.o.o("musicVolumeSeekBar");
            throw null;
        }
        mJTextSeekBar6.setValue(f18.floatValue() * f19);
        MJTextSeekBar mJTextSeekBar7 = this.Q;
        if (mJTextSeekBar7 == null) {
            kotlin.jvm.internal.o.o("musicVolumeSeekBar");
            throw null;
        }
        mJTextSeekBar7.setVisibility(0);
        TextView textView4 = this.S;
        if (textView4 != null) {
            textView4.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("musicText");
            throw null;
        }
    }

    public final void M(boolean z16) {
        int i16 = z16 ? R.drawable.a0n : R.drawable.f37759c1;
        TextView textView = this.U;
        if (textView != null) {
            textView.setCompoundDrawablesWithIntrinsicBounds(i16, 0, 0, 0);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.djn, bodyContainerLayout);
    }

    public final di5.a getOnAttached() {
        return this.L;
    }

    public final di5.l getOnAutoAdjustStateChange() {
        return this.M;
    }

    public final di5.l getOnMusicVolumeChangedListener() {
        return this.K;
    }

    public final di5.l getOnNarrationVolumeChangeListener() {
        return this.I;
    }

    public final di5.l getOnOSTVolumeChangedListener() {
        return this.f313225J;
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String strR = is4.a.r(getContext(), R.string.llm);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        return strR;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.b(this, this.T, null);
        di5.a aVar = this.L;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void setOnAttached(di5.a aVar) {
        this.L = aVar;
    }

    public final void setOnAutoAdjustStateChange(di5.l lVar) {
        this.M = lVar;
    }

    public final void setOnMusicVolumeChangedListener(di5.l lVar) {
        this.K = lVar;
    }

    public final void setOnNarrationVolumeChangeListener(di5.l lVar) {
        this.I = lVar;
    }

    public final void setOnOSTVolumeChangedListener(di5.l lVar) {
        this.f313225J = lVar;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void u(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        View viewFindViewById = findViewById(R.id.qm7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.N = (MJTextSeekBar) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.q8w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.P = (MJTextSeekBar) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f40089qh4);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.Q = (MJTextSeekBar) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f43615qr0);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = findViewById(R.id.f43618qb5);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.R = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.qqy);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.S = (TextView) viewFindViewById6;
        this.T = findViewById(R.id.h_);
        this.U = (TextView) findViewById(R.id.f43589qw);
        MJTextSeekBar mJTextSeekBar = this.N;
        if (mJTextSeekBar == null) {
            kotlin.jvm.internal.o.o("narrationVolumeSeekBar");
            throw null;
        }
        mJTextSeekBar.setOnSeekBarChangeListener(new q2(this));
        MJTextSeekBar mJTextSeekBar2 = this.P;
        if (mJTextSeekBar2 == null) {
            kotlin.jvm.internal.o.o("ostVolumeSeekBar");
            throw null;
        }
        mJTextSeekBar2.setOnSeekBarChangeListener(new r2(this));
        MJTextSeekBar mJTextSeekBar3 = this.Q;
        if (mJTextSeekBar3 == null) {
            kotlin.jvm.internal.o.o("musicVolumeSeekBar");
            throw null;
        }
        mJTextSeekBar3.setOnSeekBarChangeListener(new s2(this));
        View view = this.T;
        if (view != null) {
            view.setOnClickListener(new t2(this));
        }
    }
}
