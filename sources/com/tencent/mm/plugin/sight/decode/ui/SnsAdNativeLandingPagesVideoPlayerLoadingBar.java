package com.tencent.mm.plugin.sight.decode.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import oq3.d;
import oq3.e;
import oq3.o;
import oq3.p;

/* loaded from: classes14.dex */
public class SnsAdNativeLandingPagesVideoPlayerLoadingBar extends RelativeLayout implements d {

    /* renamed from: d, reason: collision with root package name */
    public e f152738d;

    /* renamed from: e, reason: collision with root package name */
    public View f152739e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f152740f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f152741g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f152742h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f152743i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f152744m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f152745n;

    /* renamed from: o, reason: collision with root package name */
    public int f152746o;

    /* renamed from: p, reason: collision with root package name */
    public int f152747p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f152748q;

    /* renamed from: r, reason: collision with root package name */
    public float f152749r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f152750s;

    /* renamed from: t, reason: collision with root package name */
    public int f152751t;

    /* renamed from: u, reason: collision with root package name */
    public int f152752u;

    /* renamed from: v, reason: collision with root package name */
    public int f152753v;

    /* renamed from: w, reason: collision with root package name */
    public int f152754w;

    public SnsAdNativeLandingPagesVideoPlayerLoadingBar(Context context) {
        super(context);
        this.f152738d = null;
        this.f152739e = null;
        this.f152741g = null;
        this.f152742h = null;
        this.f152743i = null;
        this.f152746o = 0;
        this.f152747p = 0;
        this.f152748q = false;
        this.f152749r = 0.0f;
        this.f152750s = false;
        this.f152751t = -1;
        this.f152752u = -1;
        this.f152753v = -1;
        this.f152754w = -1;
        e();
    }

    public static int b(SnsAdNativeLandingPagesVideoPlayerLoadingBar snsAdNativeLandingPagesVideoPlayerLoadingBar, int i16) {
        int width = ((snsAdNativeLandingPagesVideoPlayerLoadingBar.f152742h.getWidth() - snsAdNativeLandingPagesVideoPlayerLoadingBar.f152742h.getPaddingLeft()) - snsAdNativeLandingPagesVideoPlayerLoadingBar.f152742h.getPaddingRight()) / 2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) snsAdNativeLandingPagesVideoPlayerLoadingBar.f152741g.getLayoutParams();
        if (i16 < (layoutParams.leftMargin - snsAdNativeLandingPagesVideoPlayerLoadingBar.f152742h.getPaddingLeft()) - width) {
            i16 = layoutParams.leftMargin - snsAdNativeLandingPagesVideoPlayerLoadingBar.f152742h.getPaddingLeft();
        } else if (i16 > snsAdNativeLandingPagesVideoPlayerLoadingBar.getBarLen()) {
            i16 = snsAdNativeLandingPagesVideoPlayerLoadingBar.getBarLen();
        }
        return i16 - width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBarLen() {
        return this.f152741g.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTimeByBarPoint() {
        int paddingLeft = (int) ((((((FrameLayout.LayoutParams) this.f152742h.getLayoutParams()).leftMargin - (((FrameLayout.LayoutParams) this.f152741g.getLayoutParams()).leftMargin - this.f152742h.getPaddingLeft())) * 1.0d) / getBarLen()) * this.f152746o);
        if (paddingLeft < 0) {
            return 0;
        }
        return paddingLeft;
    }

    @Override // oq3.d
    public void a(int i16) {
        this.f152747p = i16;
        h();
    }

    public final void e() {
        View viewInflate = View.inflate(getContext(), R.layout.cq6, this);
        this.f152739e = viewInflate;
        this.f152740f = (ImageView) viewInflate.findViewById(R.id.kxj);
        this.f152741g = (ImageView) this.f152739e.findViewById(R.id.kxi);
        this.f152742h = (ImageView) this.f152739e.findViewById(R.id.kxm);
        this.f152743i = (ImageView) this.f152739e.findViewById(R.id.kwj);
        this.f152744m = (TextView) this.f152739e.findViewById(R.id.kwl);
        this.f152745n = (TextView) this.f152739e.findViewById(R.id.kxa);
        this.f152742h.setOnTouchListener(new o(this));
    }

    public String f(int i16) {
        if (i16 < 10) {
            return "0" + i16;
        }
        return i16 + "";
    }

    @Override // oq3.d
    public void g() {
    }

    public boolean getIsPlay() {
        return this.f152750s;
    }

    @Override // oq3.d
    public int getVideoTotalTime() {
        return this.f152746o;
    }

    public void h() {
        if (this.f152746o == 0 || this.f152748q || this.f152742h == null || getBarLen() == 0) {
            return;
        }
        int width = ((this.f152742h.getWidth() - this.f152742h.getPaddingLeft()) - this.f152742h.getPaddingRight()) / 2;
        this.f152744m.setText(f(this.f152747p / 60) + ":" + f(this.f152747p % 60));
        int paddingLeft = ((FrameLayout.LayoutParams) this.f152741g.getLayoutParams()).leftMargin - this.f152742h.getPaddingLeft();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f152742h.getLayoutParams();
        layoutParams.leftMargin = (((int) (((((double) this.f152747p) * 1.0d) / ((double) this.f152746o)) * ((double) getBarLen()))) + paddingLeft) - width;
        this.f152742h.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f152740f.getLayoutParams();
        layoutParams2.width = (int) (((this.f152747p * 1.0d) / this.f152746o) * getBarLen());
        this.f152740f.setLayoutParams(layoutParams2);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (i16 != this.f152751t || i17 != this.f152752u || i18 != this.f152753v || i19 != this.f152754w) {
            h();
        }
        this.f152751t = i16;
        this.f152752u = i17;
        this.f152753v = i18;
        this.f152754w = i19;
    }

    @Override // oq3.d
    public void setIplaySeekCallback(e eVar) {
        this.f152738d = eVar;
    }

    @Override // oq3.d
    public void setIsPlay(boolean z16) {
        this.f152750s = z16;
        if (z16) {
            this.f152743i.setImageResource(R.raw.media_player_pause_btn);
        } else {
            this.f152743i.setImageResource(R.raw.media_player_play_btn);
        }
    }

    @Override // oq3.d
    public void setOnPlayButtonClickListener(View.OnClickListener onClickListener) {
        this.f152743i.setOnClickListener(onClickListener);
    }

    @Override // oq3.d, com.tencent.mm.pluginsdk.ui.f1
    public void setVideoTotalTime(int i16) {
        if (this.f152742h.isShown() && this.f152742h.getWidth() == 0) {
            post(new p(this, i16));
            return;
        }
        this.f152746o = i16;
        this.f152747p = 0;
        this.f152745n.setText(f(this.f152746o / 60) + ":" + f(this.f152746o % 60));
        h();
    }

    public SnsAdNativeLandingPagesVideoPlayerLoadingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f152738d = null;
        this.f152739e = null;
        this.f152741g = null;
        this.f152742h = null;
        this.f152743i = null;
        this.f152746o = 0;
        this.f152747p = 0;
        this.f152748q = false;
        this.f152749r = 0.0f;
        this.f152750s = false;
        this.f152751t = -1;
        this.f152752u = -1;
        this.f152753v = -1;
        this.f152754w = -1;
        e();
    }

    public SnsAdNativeLandingPagesVideoPlayerLoadingBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f152738d = null;
        this.f152739e = null;
        this.f152741g = null;
        this.f152742h = null;
        this.f152743i = null;
        this.f152746o = 0;
        this.f152747p = 0;
        this.f152748q = false;
        this.f152749r = 0.0f;
        this.f152750s = false;
        this.f152751t = -1;
        this.f152752u = -1;
        this.f152753v = -1;
        this.f152754w = -1;
        e();
    }
}
