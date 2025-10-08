package com.tencent.mm.plugin.appbrand.jsapi.video.progressbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import c71.f1;
import c71.i;
import c71.j1;
import c71.k1;
import c71.l1;
import c71.m;
import c71.n1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import r71.d;
import r71.e;
import r71.f;

/* loaded from: classes14.dex */
public class AppBrandVideoViewControlBar extends VideoPlayerSeekBar implements f1 {

    /* renamed from: p1, reason: collision with root package name */
    public static final /* synthetic */ int f78732p1 = 0;
    public ImageView C;
    public ImageView D;
    public LinearLayout E;
    public ImageView F;
    public FrameLayout G;
    public ImageView H;
    public ImageView I;

    /* renamed from: J, reason: collision with root package name */
    public ImageView f78733J;
    public TextView K;
    public LinearLayout L;
    public LinearLayout M;
    public n1 N;
    public e4 P;
    public e4 Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* renamed from: l1, reason: collision with root package name */
    public final ConcurrentLinkedQueue f78734l1;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f78735p0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f78736x0;

    /* renamed from: y0, reason: collision with root package name */
    public j1 f78737y0;

    public AppBrandVideoViewControlBar(Context context) {
        super(context);
        this.f78736x0 = true;
        this.f78734l1 = new ConcurrentLinkedQueue();
    }

    @Override // c71.f1
    public boolean A() {
        return this.G != null && getVisibility() == 0 && this.G.getVisibility() == 0;
    }

    @Override // c71.f1
    public void B() {
        if (this.W && this.f78735p0) {
            this.I.setVisibility(0);
        }
    }

    @Override // c71.f1
    public void C() {
        setVisibility(0);
        if (this.f78736x0) {
            if (this.P == null) {
                this.P = new e4(new e(this), false);
            }
            this.P.d();
            this.P.c(7000L, 7000L);
        }
    }

    @Override // c71.f1
    public boolean D() {
        return this.S;
    }

    @Override // c71.f1
    public void E() {
        e4 e4Var = this.Q;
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
        this.R = false;
        h();
    }

    @Override // c71.f1
    public boolean H() {
        return this.f78736x0;
    }

    @Override // c71.f1
    public void I() {
        if (this.Q == null) {
            this.Q = new e4(new f(this), true);
        }
        l();
        this.Q.d();
        this.Q.c(500L, 500L);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar, c71.f1
    public void a(int i16) {
        super.a(i16);
        int i17 = this.f78723p;
        int i18 = this.f78722o;
        j1 j1Var = this.f78737y0;
        if (j1Var != null) {
            ((m) j1Var).a(i17, i18);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar, com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar
    public void b() {
        super.b();
        this.C = (ImageView) this.f78715e.findViewById(R.id.ggy);
        this.D = (ImageView) this.f78715e.findViewById(R.id.f40648cq4);
        this.F = (ImageView) this.f78715e.findViewById(R.id.kxk);
        this.G = (FrameLayout) this.f78715e.findViewById(R.id.kxn);
        this.E = (LinearLayout) findViewById(R.id.m7g);
        this.H = (ImageView) findViewById(R.id.k0y);
        this.I = (ImageView) findViewById(R.id.bdx);
        this.f78733J = (ImageView) findViewById(R.id.djo);
        this.K = (TextView) findViewById(R.id.obc);
        this.L = (LinearLayout) findViewById(R.id.ghm);
        this.M = (LinearLayout) findViewById(R.id.kxh);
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
        j1 j1Var = this.f78737y0;
        if (j1Var != null) {
            ((m) j1Var).a(i16, i17);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar, com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.f44211hl;
    }

    public final void h() {
        ViewGroup.LayoutParams layoutParams = this.E.getLayoutParams();
        if (this.R) {
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.f36917o8);
        } else {
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.f36909o0);
        }
        this.E.setLayoutParams(layoutParams);
        int dimensionPixelSize = this.R ? getResources().getDimensionPixelSize(R.dimen.f36918o9) : getResources().getDimensionPixelSize(R.dimen.f36910o1);
        this.E.setPadding(0, 0, dimensionPixelSize, 0);
        LinearLayout linearLayout = this.L;
        if (linearLayout != null) {
            linearLayout.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        }
        i();
        if (this.R) {
            this.L.setVisibility(0);
        } else {
            this.L.setVisibility(8);
        }
        float dimensionPixelSize2 = this.R ? getResources().getDimensionPixelSize(R.dimen.o_) : getResources().getDimensionPixelSize(R.dimen.f36913o4);
        this.f78720m.setTextSize(0, dimensionPixelSize2);
        this.f78721n.setTextSize(0, dimensionPixelSize2);
        int dimensionPixelSize3 = this.R ? getResources().getDimensionPixelSize(R.dimen.f36916o7) : getResources().getDimensionPixelSize(R.dimen.f36908nz);
        ImageView imageView = this.f78719i;
        if (imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            marginLayoutParams.setMarginStart(dimensionPixelSize3);
            this.f78719i.setLayoutParams(marginLayoutParams);
        }
        LinearLayout linearLayout2 = this.M;
        if (linearLayout2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) linearLayout2.getLayoutParams();
            marginLayoutParams2.setMarginStart(dimensionPixelSize3);
            this.M.setLayoutParams(marginLayoutParams2);
        }
        ImageView imageView2 = this.D;
        if (imageView2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
            marginLayoutParams3.setMarginStart(dimensionPixelSize3);
            this.D.setLayoutParams(marginLayoutParams3);
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) imageView3.getLayoutParams();
            marginLayoutParams4.setMarginStart(dimensionPixelSize3);
            this.H.setLayoutParams(marginLayoutParams4);
        }
        ImageView imageView4 = this.C;
        if (imageView4 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) imageView4.getLayoutParams();
            marginLayoutParams5.setMarginStart(dimensionPixelSize3);
            this.C.setLayoutParams(marginLayoutParams5);
        }
    }

    @Override // c71.f1
    public void hide() {
        setVisibility(8);
    }

    public void i() {
        if (!this.T) {
            this.C.setVisibility(8);
            return;
        }
        this.C.setVisibility(0);
        if (this.R) {
            this.C.setImageResource(R.raw.app_brand_video_fullscreen_exit_btn);
        } else {
            this.C.setImageResource(R.raw.app_brand_video_fullscreen_btn);
        }
    }

    @Override // c71.f1
    public boolean isShow() {
        return getVisibility() == 0;
    }

    public final void j() {
        if (!this.W) {
            this.f78719i.setVisibility(8);
            this.I.setVisibility(8);
        } else if (this.f78735p0) {
            this.f78719i.setVisibility(8);
            this.I.setVisibility(0);
        } else {
            this.f78719i.setVisibility(0);
            this.I.setVisibility(8);
        }
    }

    public final void k() {
        boolean z16 = this.V ? this.U : false;
        this.G.setVisibility(z16 ? 0 : 8);
        this.f78720m.setVisibility(z16 ? 0 : 8);
        this.f78721n.setVisibility(z16 ? 0 : 8);
    }

    public final boolean l() {
        n1 n1Var = this.N;
        if (n1Var == null) {
            m2.j("MicroMsg.AppBrandVideoViewControlBar", "updateMiddleBar mStatePorter null", null);
            return false;
        }
        int cacheTimeSec = ((i) n1Var).f19943a.f78612f.getCacheTimeSec();
        int videoDurationSec = ((i) this.N).f19943a.f78612f.getVideoDurationSec();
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
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F.getLayoutParams();
        layoutParams.width = i16;
        this.F.setLayoutParams(layoutParams);
        return true;
    }

    @Override // c71.f1
    public void onDestroy() {
        e4 e4Var = this.Q;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = this.P;
        if (e4Var2 != null) {
            e4Var2.d();
        }
    }

    public void setAutoHide(boolean z16) {
        this.f78736x0 = z16;
    }

    @Override // c71.f1
    public void setDanmakuBtnOnClickListener(l1 l1Var) {
        this.D.setOnClickListener(new d(this, l1Var));
    }

    @Override // c71.f1
    public void setDanmakuBtnOpen(boolean z16) {
        this.S = z16;
        if (z16) {
            this.D.setImageResource(R.raw.app_brand_video_danmu_on);
        } else {
            this.D.setImageResource(R.raw.app_brand_video_danmu_off);
        }
    }

    @Override // c71.f1
    public void setExitFullScreenBtnOnClickListener(View.OnClickListener onClickListener) {
        this.f78733J.setOnClickListener(onClickListener);
    }

    @Override // c71.f1
    public void setFullScreenBtnOnClickListener(View.OnClickListener onClickListener) {
        this.C.setOnClickListener(onClickListener);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar, com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar, c71.f1
    public void setIsPlay(boolean z16) {
        if (z16) {
            this.f78719i.setImageResource(R.raw.app_brand_video_play_btn_pause);
            this.I.setImageResource(R.raw.app_brand_video_play_btn_pause);
        } else {
            this.f78719i.setImageResource(R.raw.app_brand_video_play_btn_play);
            this.I.setImageResource(R.raw.app_brand_video_play_btn_play);
        }
    }

    @Override // c71.f1
    public void setMuteBtnOnClickListener(View.OnClickListener onClickListener) {
        this.H.setOnClickListener(onClickListener);
    }

    @Override // c71.f1
    public void setMuteBtnState(boolean z16) {
        if (z16) {
            this.H.setImageResource(R.raw.app_brand_video_mute_btn_off);
        } else {
            this.H.setImageResource(R.raw.app_brand_video_mute_btn_on);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar, c71.f1
    public void setOnPlayButtonClickListener(View.OnClickListener onClickListener) {
        super.setOnPlayButtonClickListener(onClickListener);
        this.I.setOnClickListener(onClickListener);
    }

    @Override // c71.f1
    public void setOnUpdateProgressLenListener(j1 j1Var) {
        this.f78737y0 = j1Var;
    }

    @Override // c71.f1
    public void setPlayBtnInCenterPosition(boolean z16) {
        this.f78735p0 = z16;
        j();
    }

    @Override // c71.f1
    public void setShowControlProgress(boolean z16) {
        this.V = z16;
        k();
    }

    @Override // c71.f1
    public void setShowDanmakuBtn(boolean z16) {
        if (z16) {
            this.D.setVisibility(0);
        } else {
            this.D.setVisibility(8);
        }
    }

    @Override // c71.f1
    public void setShowFullScreenBtn(boolean z16) {
        this.T = z16;
        i();
        if (this.R) {
            this.L.setVisibility(0);
        } else {
            this.L.setVisibility(8);
        }
    }

    @Override // c71.f1
    public void setShowMuteBtn(boolean z16) {
        this.H.setVisibility(z16 ? 0 : 8);
    }

    @Override // c71.f1
    public void setShowPlayBtn(boolean z16) {
        this.W = z16;
        j();
    }

    @Override // c71.f1
    public void setShowProgress(boolean z16) {
        this.U = z16;
        k();
    }

    @Override // c71.f1
    public void setStatePorter(n1 n1Var) {
        this.N = n1Var;
    }

    @Override // c71.f1
    public void setTitle(String str) {
        if (x8.K0(str)) {
            return;
        }
        this.K.setText(str);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f78734l1;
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
        this.R = true;
        h();
    }

    @Override // c71.f1
    public void w() {
        e4 e4Var = this.P;
        if (e4Var != null) {
            e4Var.d();
            this.P.c(7000L, 7000L);
        }
    }

    @Override // c71.f1
    public void x(k1 k1Var) {
        this.f78734l1.add(k1Var);
    }

    @Override // c71.f1
    public boolean y() {
        return this.R;
    }

    @Override // c71.f1
    public void z() {
        if (this.W && this.f78735p0) {
            this.I.setVisibility(8);
        }
    }

    public AppBrandVideoViewControlBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78736x0 = true;
        this.f78734l1 = new ConcurrentLinkedQueue();
    }

    public AppBrandVideoViewControlBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f78736x0 = true;
        this.f78734l1 = new ConcurrentLinkedQueue();
    }
}
