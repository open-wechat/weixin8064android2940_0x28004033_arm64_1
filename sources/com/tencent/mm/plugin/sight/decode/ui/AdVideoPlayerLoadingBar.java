package com.tencent.mm.plugin.sight.decode.ui;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import oq3.a;
import oq3.b;
import oq3.c;
import oq3.d;
import oq3.e;

/* loaded from: classes3.dex */
public class AdVideoPlayerLoadingBar extends RelativeLayout implements d {

    /* renamed from: d, reason: collision with root package name */
    public e f152719d;

    /* renamed from: e, reason: collision with root package name */
    public View f152720e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f152721f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f152722g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f152723h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f152724i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f152725m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f152726n;

    /* renamed from: o, reason: collision with root package name */
    public int f152727o;

    /* renamed from: p, reason: collision with root package name */
    public int f152728p;

    /* renamed from: q, reason: collision with root package name */
    public int f152729q;

    /* renamed from: r, reason: collision with root package name */
    public int f152730r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f152731s;

    /* renamed from: t, reason: collision with root package name */
    public float f152732t;

    /* renamed from: u, reason: collision with root package name */
    public int f152733u;

    /* renamed from: v, reason: collision with root package name */
    public int f152734v;

    /* renamed from: w, reason: collision with root package name */
    public int f152735w;

    /* renamed from: x, reason: collision with root package name */
    public int f152736x;

    public AdVideoPlayerLoadingBar(Context context) {
        super(context);
        this.f152719d = null;
        this.f152720e = null;
        this.f152722g = null;
        this.f152723h = null;
        this.f152724i = null;
        this.f152727o = 0;
        this.f152728p = 0;
        this.f152729q = 0;
        this.f152730r = 0;
        this.f152731s = false;
        this.f152732t = 0.0f;
        this.f152733u = -1;
        this.f152734v = -1;
        this.f152735w = -1;
        this.f152736x = -1;
        m();
    }

    public void a(int i16) {
        this.f152728p = i16;
        o();
    }

    public void c(int i16) {
        a(i16);
    }

    public void e(boolean z16) {
        setIsPlay(z16);
    }

    @Override // oq3.d
    public void g() {
        this.f152729q = 0;
    }

    public int getBarLen() {
        if (this.f152729q <= 0) {
            this.f152729q = this.f152722g.getWidth();
        }
        return this.f152729q;
    }

    public int getBarPointWidth() {
        if (this.f152730r <= 0) {
            this.f152730r = this.f152723h.getWidth();
        }
        return this.f152730r;
    }

    public int getCurrentTimeByBarPoint() {
        return Math.max(0, (int) (((((((FrameLayout.LayoutParams) this.f152723h.getLayoutParams()).leftMargin - (((FrameLayout.LayoutParams) this.f152722g.getLayoutParams()).leftMargin - this.f152723h.getPaddingLeft())) + (((getBarPointWidth() - this.f152723h.getPaddingLeft()) - this.f152723h.getPaddingRight()) / 2)) * 1.0d) / getBarLen()) * this.f152727o));
    }

    public int getLayoutId() {
        return R.layout.d3m;
    }

    @Override // oq3.d
    public int getVideoTotalTime() {
        return this.f152727o;
    }

    public int getmPosition() {
        return this.f152728p;
    }

    public void m() {
        View viewInflate = View.inflate(getContext(), getLayoutId(), this);
        this.f152720e = viewInflate;
        this.f152721f = (ImageView) viewInflate.findViewById(R.id.kxj);
        this.f152722g = (ImageView) this.f152720e.findViewById(R.id.kxi);
        this.f152723h = (ImageView) this.f152720e.findViewById(R.id.kxm);
        this.f152724i = (ImageView) this.f152720e.findViewById(R.id.kwj);
        this.f152725m = (TextView) this.f152720e.findViewById(R.id.kwl);
        this.f152726n = (TextView) this.f152720e.findViewById(R.id.kxa);
        this.f152723h.setOnTouchListener(new a(this));
        this.f152723h.post(new b(this));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f152721f.getLayoutParams();
        layoutParams.width = 0;
        this.f152721f.setLayoutParams(layoutParams);
    }

    public String n(int i16) {
        if (i16 < 10) {
            return "0" + i16;
        }
        return i16 + "";
    }

    public void o() {
        if (this.f152727o == 0 || this.f152731s || this.f152723h == null || getBarLen() == 0) {
            return;
        }
        int barPointWidth = ((getBarPointWidth() - this.f152723h.getPaddingLeft()) - this.f152723h.getPaddingRight()) / 2;
        this.f152725m.setText(n(this.f152728p / 60) + ":" + n(this.f152728p % 60));
        int paddingLeft = ((FrameLayout.LayoutParams) this.f152722g.getLayoutParams()).leftMargin - this.f152723h.getPaddingLeft();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f152723h.getLayoutParams();
        layoutParams.leftMargin = (((int) (((((double) this.f152728p) * 1.0d) / ((double) this.f152727o)) * ((double) getBarLen()))) + paddingLeft) - barPointWidth;
        this.f152723h.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f152721f.getLayoutParams();
        layoutParams2.width = (int) (((this.f152728p * 1.0d) / this.f152727o) * getBarLen());
        this.f152721f.setLayoutParams(layoutParams2);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        this.f152729q = 0;
        if (i16 != this.f152733u || i17 != this.f152734v || i18 != this.f152735w || i19 != this.f152736x) {
            o();
        }
        this.f152733u = i16;
        this.f152734v = i17;
        this.f152735w = i18;
        this.f152736x = i19;
    }

    public void q() {
        this.f152726n.setText(n(this.f152727o / 60) + ":" + n(this.f152727o % 60));
        o();
    }

    @Override // oq3.d
    public void setIplaySeekCallback(e eVar) {
        this.f152719d = eVar;
    }

    public void setIsPlay(boolean z16) {
        if (z16) {
            this.f152724i.setImageResource(R.raw.media_player_pause_btn);
        } else {
            this.f152724i.setImageResource(R.raw.media_player_play_btn);
        }
    }

    @Override // oq3.d
    public void setOnPlayButtonClickListener(View.OnClickListener onClickListener) {
        this.f152724i.setOnClickListener(onClickListener);
    }

    public void setVideoTotalTime(int i16) {
        this.f152727o = i16;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            post(new c(this));
        } else {
            q();
        }
    }

    public AdVideoPlayerLoadingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f152719d = null;
        this.f152720e = null;
        this.f152722g = null;
        this.f152723h = null;
        this.f152724i = null;
        this.f152727o = 0;
        this.f152728p = 0;
        this.f152729q = 0;
        this.f152730r = 0;
        this.f152731s = false;
        this.f152732t = 0.0f;
        this.f152733u = -1;
        this.f152734v = -1;
        this.f152735w = -1;
        this.f152736x = -1;
        m();
    }

    public AdVideoPlayerLoadingBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f152719d = null;
        this.f152720e = null;
        this.f152722g = null;
        this.f152723h = null;
        this.f152724i = null;
        this.f152727o = 0;
        this.f152728p = 0;
        this.f152729q = 0;
        this.f152730r = 0;
        this.f152731s = false;
        this.f152732t = 0.0f;
        this.f152733u = -1;
        this.f152734v = -1;
        this.f152735w = -1;
        this.f152736x = -1;
        m();
    }
}
