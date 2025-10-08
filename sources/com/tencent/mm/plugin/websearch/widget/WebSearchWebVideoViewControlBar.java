package com.tencent.mm.plugin.websearch.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import dj4.j;
import ui4.g;
import ui4.i;

/* loaded from: classes13.dex */
public class WebSearchWebVideoViewControlBar extends WebSearchVideoPlayerSeekBar {
    public static int P = -1;
    public ImageView E;
    public ImageView F;
    public RelativeLayout G;
    public ImageView H;
    public FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public ImageView f171690J;
    public i K;
    public e4 L;
    public e4 M;
    public boolean N;

    public WebSearchWebVideoViewControlBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void A() {
        e4 e4Var = this.L;
        if (e4Var != null) {
            e4Var.d();
            this.L.c(2000L, 2000L);
        }
    }

    public final void B() {
        if (this.N) {
            if (this.f171689z) {
                this.f152724i.setImageResource(R.drawable.c6_);
                return;
            } else {
                this.f152724i.setImageResource(R.drawable.c6d);
                return;
            }
        }
        if (this.f171689z) {
            this.f152724i.setImageResource(R.drawable.c6_);
        } else {
            this.f152724i.setImageResource(R.drawable.c6d);
        }
    }

    public void C(boolean z16) {
        if (getVisibility() == 0) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (z16) {
            this.f152724i.setVisibility(8);
        } else {
            this.f152724i.setVisibility(0);
        }
        if (this.L == null) {
            this.L = new e4(new g(this), false);
        }
        this.L.d();
        this.L.c(2000L, 2000L);
    }

    public final boolean D() {
        i iVar = this.K;
        if (iVar == null) {
            m2.j("MicroMsg.FtsWebVideoViewControlBar", "updateMiddleBar mStatePorter null", null);
            return false;
        }
        int cacheTimeSec = ((j) iVar).f212004a.f172032e.getCacheTimeSec();
        int videoDurationSec = ((j) this.K).f212004a.f172032e.getVideoDurationSec();
        if (cacheTimeSec < 0 || videoDurationSec < 0) {
            return false;
        }
        int width = this.I.getWidth();
        if (width <= 0) {
            return true;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.H.getLayoutParams();
        if (videoDurationSec != 0) {
            width = (int) (width * (1.0f - (cacheTimeSec / videoDurationSec)));
        }
        if (width <= 0) {
            width = 0;
        }
        layoutParams.rightMargin = width + P;
        this.H.setLayoutParams(layoutParams);
        return cacheTimeSec < videoDurationSec || videoDurationSec == 0;
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, com.tencent.mm.pluginsdk.ui.f1
    public void c(int i16) {
        a((int) Math.ceil((((j) this.K).f212004a.f172032e.getCurrPosMs() * 1.0d) / 1000.0d));
    }

    @Override // com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getBarPointWidth() {
        return this.f152723h.getWidth();
    }

    public ImageView getExitFullscreenIv() {
        return this.f171690J;
    }

    @Override // com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.bdb;
    }

    @Override // com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public void m() {
        super.m();
        this.E = (ImageView) this.f152720e.findViewById(R.id.ggy);
        this.F = (ImageView) this.f152720e.findViewById(R.id.p5c);
        this.H = (ImageView) this.f152720e.findViewById(R.id.kxk);
        this.I = (FrameLayout) this.f152720e.findViewById(R.id.kxn);
        this.G = (RelativeLayout) findViewById(R.id.m7g);
        this.f171690J = (ImageView) this.f152720e.findViewById(R.id.djo);
        if (P < 0) {
            P = getResources().getDimensionPixelSize(R.dimen.a1v);
        }
    }

    public void setEnterFullScreenBtnClickListener(View.OnClickListener onClickListener) {
        this.E.setOnClickListener(onClickListener);
    }

    public void setExitFullScreenBtnClickListener(View.OnClickListener onClickListener) {
        this.f171690J.setOnClickListener(onClickListener);
    }

    @Override // com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d
    public void setIsPlay(boolean z16) {
        this.f171689z = z16;
        B();
    }

    public void setMuteBtnOnClickListener(View.OnClickListener onClickListener) {
        this.F.setOnClickListener(onClickListener);
    }

    public void setStatePorter(i iVar) {
        this.K = iVar;
    }

    public final void z() {
        ViewGroup.LayoutParams layoutParams = this.G.getLayoutParams();
        if (this.N) {
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.a1t);
        } else {
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.a1r);
        }
        this.G.setLayoutParams(layoutParams);
        if (this.N) {
            this.E.setImageResource(R.raw.icons_fts_web_video_fullscreen_op_fullscreen_btn);
            this.E.setVisibility(8);
            this.f171690J.setVisibility(0);
        } else {
            this.f171690J.setVisibility(8);
            this.E.setVisibility(0);
            this.E.setImageResource(R.drawable.c6b);
        }
        B();
        float dimensionPixelSize = this.N ? getResources().getDimensionPixelSize(R.dimen.a1u) : getResources().getDimensionPixelSize(R.dimen.a1s);
        this.f152725m.setTextSize(0, dimensionPixelSize);
        this.f152726n.setTextSize(0, dimensionPixelSize);
    }

    public WebSearchWebVideoViewControlBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
