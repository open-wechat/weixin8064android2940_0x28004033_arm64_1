package com.tencent.mm.plugin.brandservice.ui.timeline.video.lite;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import c71.f1;
import c71.i;
import c71.j1;
import c71.k1;
import c71.l1;
import c71.m;
import c71.n1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import zk1.a;
import zk1.b;
import zk1.c;
import zk1.e;

/* loaded from: classes14.dex */
public class VideoLiteControBar extends VideoPlayerSeekBar implements f1 {
    public static final /* synthetic */ int U = 0;
    public ImageView C;
    public ImageView D;
    public View E;
    public View F;
    public n1 G;
    public e4 H;
    public e4 I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f89157J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean P;
    public boolean Q;
    public c R;
    public j1 S;
    public final ConcurrentLinkedQueue T;

    public VideoLiteControBar(Context context) {
        super(context);
        this.Q = true;
        this.T = new ConcurrentLinkedQueue();
    }

    @Override // c71.f1
    public boolean A() {
        return false;
    }

    @Override // c71.f1
    public void B() {
    }

    @Override // c71.f1
    public void C() {
        setVisibility(0);
        if (this.Q) {
            if (this.H == null) {
                this.H = new e4(new a(this), false);
            }
            this.H.d();
            this.H.c(7000L, 7000L);
        }
    }

    @Override // c71.f1
    public boolean D() {
        return this.K;
    }

    @Override // c71.f1
    public void E() {
        e4 e4Var = this.I;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    @Override // c71.f1
    public void F() {
        if (isShow()) {
            setVisibility(8);
        } else {
            C();
        }
    }

    @Override // c71.f1
    public void G() {
        this.f89157J = false;
        h();
    }

    @Override // c71.f1
    public boolean H() {
        return this.Q;
    }

    @Override // c71.f1
    public void I() {
        if (this.I == null) {
            this.I = new e4(new b(this), true);
        }
        k();
        this.I.d();
        this.I.c(500L, 500L);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar, c71.f1
    public void a(int i16) {
        super.a(i16);
        int i17 = this.f78723p;
        int i18 = this.f78722o;
        j1 j1Var = this.S;
        if (j1Var != null) {
            ((m) j1Var).a(i17, i18);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar, com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar
    public void b() {
        super.b();
        this.C = (ImageView) this.f78715e.findViewById(R.id.kxk);
        this.D = (ImageView) findViewById(R.id.oy5);
        this.E = findViewById(R.id.m7g);
        this.F = findViewById(R.id.ci_);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar, com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar
    public void d() {
        if (this.f78722o == 0 || this.f78726s || this.f78718h == null) {
            return;
        }
        this.f78720m.setText(c(this.f78723p / 60) + ":" + c(this.f78723p % 60));
        if (getBarLen() == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f78718h.getLayoutParams();
        int barLen = getBarLen();
        layoutParams.leftMargin = g(this.f78723p, barLen);
        this.f78718h.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f78716f.getLayoutParams();
        layoutParams2.width = (int) (((this.f78723p * 1.0d) / this.f78722o) * barLen);
        this.f78716f.setLayoutParams(layoutParams2);
        requestLayout();
        int i16 = this.f78723p;
        int i17 = this.f78722o;
        j1 j1Var = this.S;
        if (j1Var != null) {
            ((m) j1Var).a(i16, i17);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar, com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.d3j;
    }

    public final void h() {
        float dimensionPixelSize = this.f89157J ? getResources().getDimensionPixelSize(R.dimen.o_) : getResources().getDimensionPixelSize(R.dimen.f36913o4);
        this.f78720m.setTextSize(0, dimensionPixelSize);
        this.f78721n.setTextSize(0, dimensionPixelSize);
        int dimensionPixelSize2 = this.f89157J ? getResources().getDimensionPixelSize(R.dimen.f36916o7) : getResources().getDimensionPixelSize(R.dimen.f36908nz);
        ImageView imageView = this.f78719i;
        if (imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            marginLayoutParams.setMarginStart(dimensionPixelSize2);
            this.f78719i.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // c71.f1
    public void hide() {
        setVisibility(8);
    }

    public final void i() {
        if (!this.N) {
            this.f78719i.setVisibility(8);
        } else if (this.P) {
            this.f78719i.setVisibility(8);
        } else {
            this.f78719i.setVisibility(0);
        }
    }

    @Override // c71.f1
    public boolean isShow() {
        return getVisibility() == 0;
    }

    public final void j() {
        boolean z16 = this.M ? this.L : false;
        this.f78720m.setVisibility(z16 ? 0 : 8);
        this.f78721n.setVisibility(z16 ? 0 : 8);
    }

    public final boolean k() {
        n1 n1Var = this.G;
        if (n1Var == null) {
            m2.j("MicroMsg.VideoLiteControlBar", "updateMiddleBar mStatePorter null", null);
            return false;
        }
        int cacheTimeSec = ((i) n1Var).f19943a.f78612f.getCacheTimeSec();
        int videoDurationSec = ((i) this.G).f19943a.f78612f.getVideoDurationSec();
        if (cacheTimeSec < 0 || videoDurationSec < 0) {
            return false;
        }
        if (cacheTimeSec > videoDurationSec) {
            cacheTimeSec = videoDurationSec;
        }
        int barLen = getBarLen();
        if (barLen <= 0) {
            return true;
        }
        int i16 = videoDurationSec != 0 ? (int) (barLen * ((cacheTimeSec * 1.0d) / videoDurationSec)) : 0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.C.getLayoutParams();
        layoutParams.width = i16;
        this.C.setLayoutParams(layoutParams);
        return true;
    }

    @Override // c71.f1
    public void onDestroy() {
        e4 e4Var = this.I;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = this.H;
        if (e4Var2 != null) {
            e4Var2.d();
        }
    }

    public void setAutoHide(boolean z16) {
        this.Q = z16;
    }

    public void setBtnCloseListener(View.OnClickListener onClickListener) {
        this.D.setOnClickListener(onClickListener);
    }

    @Override // c71.f1
    public void setDanmakuBtnOnClickListener(l1 l1Var) {
    }

    @Override // c71.f1
    public void setDanmakuBtnOpen(boolean z16) {
        this.K = z16;
    }

    @Override // c71.f1
    public void setExitFullScreenBtnOnClickListener(View.OnClickListener onClickListener) {
    }

    @Override // c71.f1
    public void setFullScreenBtnOnClickListener(View.OnClickListener onClickListener) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar, com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar, c71.f1
    public void setIsPlay(boolean z16) {
        ImageView imageView;
        if (z16) {
            this.f78719i.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_pause, -1));
        } else {
            this.f78719i.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_play, -1));
        }
        c cVar = this.R;
        if (cVar == null || (imageView = ((e) cVar).f445372a.f89161h) == null) {
            return;
        }
        imageView.setVisibility(z16 ? 8 : 0);
    }

    @Override // c71.f1
    public void setMuteBtnOnClickListener(View.OnClickListener onClickListener) {
    }

    @Override // c71.f1
    public void setMuteBtnState(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar, c71.f1
    public void setOnPlayButtonClickListener(View.OnClickListener onClickListener) {
        super.setOnPlayButtonClickListener(onClickListener);
    }

    public void setOnPlayStatusChangeListener(c cVar) {
        this.R = cVar;
    }

    @Override // c71.f1
    public void setOnUpdateProgressLenListener(j1 j1Var) {
        this.S = j1Var;
    }

    @Override // c71.f1
    public void setPlayBtnInCenterPosition(boolean z16) {
        this.P = z16;
        i();
    }

    @Override // c71.f1
    public void setShowControlProgress(boolean z16) {
        this.M = z16;
        j();
    }

    @Override // c71.f1
    public void setShowDanmakuBtn(boolean z16) {
    }

    @Override // c71.f1
    public void setShowFullScreenBtn(boolean z16) {
    }

    @Override // c71.f1
    public void setShowMuteBtn(boolean z16) {
    }

    @Override // c71.f1
    public void setShowPlayBtn(boolean z16) {
        this.N = z16;
        i();
    }

    @Override // c71.f1
    public void setShowProgress(boolean z16) {
        this.L = z16;
        j();
    }

    @Override // c71.f1
    public void setStatePorter(n1 n1Var) {
        this.G = n1Var;
    }

    @Override // c71.f1
    public void setTitle(String str) {
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.T;
        if (i16 == 0) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                k1 k1Var = (k1) it.next();
                if (k1Var != null) {
                    k1Var.a(true);
                }
            }
            return;
        }
        if (i16 == 8 || i16 == 4) {
            Iterator it5 = concurrentLinkedQueue.iterator();
            while (it5.hasNext()) {
                k1 k1Var2 = (k1) it5.next();
                if (k1Var2 != null) {
                    k1Var2.a(false);
                }
            }
        }
    }

    @Override // c71.f1
    public void v() {
        this.f89157J = true;
        h();
    }

    @Override // c71.f1
    public void w() {
        e4 e4Var = this.H;
        if (e4Var != null) {
            e4Var.d();
            this.H.c(7000L, 7000L);
        }
    }

    @Override // c71.f1
    public void x(k1 k1Var) {
        this.T.add(k1Var);
    }

    @Override // c71.f1
    public boolean y() {
        return this.f89157J;
    }

    @Override // c71.f1
    public void z() {
    }

    public VideoLiteControBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Q = true;
        this.T = new ConcurrentLinkedQueue();
    }

    public VideoLiteControBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.Q = true;
        this.T = new ConcurrentLinkedQueue();
    }
}
