package com.tencent.mm.plugin.appbrand.jsapi.video.progressbar;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import c71.i1;
import com.tencent.mm.R;
import r71.a;
import r71.b;
import r71.c;

/* loaded from: classes14.dex */
public class AdVideoPlayerLoadingBar extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public i1 f78714d;

    /* renamed from: e, reason: collision with root package name */
    public View f78715e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f78716f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f78717g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f78718h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f78719i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f78720m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f78721n;

    /* renamed from: o, reason: collision with root package name */
    public int f78722o;

    /* renamed from: p, reason: collision with root package name */
    public int f78723p;

    /* renamed from: q, reason: collision with root package name */
    public int f78724q;

    /* renamed from: r, reason: collision with root package name */
    public int f78725r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f78726s;

    /* renamed from: t, reason: collision with root package name */
    public float f78727t;

    /* renamed from: u, reason: collision with root package name */
    public int f78728u;

    /* renamed from: v, reason: collision with root package name */
    public int f78729v;

    /* renamed from: w, reason: collision with root package name */
    public int f78730w;

    /* renamed from: x, reason: collision with root package name */
    public int f78731x;

    public AdVideoPlayerLoadingBar(Context context) {
        super(context);
        this.f78714d = null;
        this.f78715e = null;
        this.f78717g = null;
        this.f78718h = null;
        this.f78719i = null;
        this.f78722o = 0;
        this.f78723p = 0;
        this.f78724q = 0;
        this.f78725r = 0;
        this.f78726s = false;
        this.f78727t = 0.0f;
        this.f78728u = -1;
        this.f78729v = -1;
        this.f78730w = -1;
        this.f78731x = -1;
        b();
    }

    public void b() {
        View viewInflate = View.inflate(getContext(), getLayoutId(), this);
        this.f78715e = viewInflate;
        this.f78716f = (ImageView) viewInflate.findViewById(R.id.kxj);
        this.f78717g = (ImageView) this.f78715e.findViewById(R.id.kxi);
        this.f78718h = (ImageView) this.f78715e.findViewById(R.id.kxm);
        this.f78719i = (ImageView) this.f78715e.findViewById(R.id.kwj);
        this.f78720m = (TextView) this.f78715e.findViewById(R.id.kwl);
        this.f78721n = (TextView) this.f78715e.findViewById(R.id.kxa);
        this.f78718h.setOnTouchListener(new a(this));
        this.f78718h.post(new b(this));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f78716f.getLayoutParams();
        layoutParams.width = 0;
        this.f78716f.setLayoutParams(layoutParams);
    }

    public String c(int i16) {
        if (i16 < 10) {
            return "0" + i16;
        }
        return i16 + "";
    }

    public void d() {
        if (this.f78722o == 0 || this.f78726s || this.f78718h == null || getBarLen() == 0) {
            return;
        }
        int barPointWidth = ((getBarPointWidth() - this.f78718h.getPaddingLeft()) - this.f78718h.getPaddingRight()) / 2;
        this.f78720m.setText(c(this.f78723p / 60) + ":" + c(this.f78723p % 60));
        int paddingLeft = ((FrameLayout.LayoutParams) this.f78717g.getLayoutParams()).leftMargin - this.f78718h.getPaddingLeft();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f78718h.getLayoutParams();
        layoutParams.leftMargin = (((int) (((((double) this.f78723p) * 1.0d) / ((double) this.f78722o)) * ((double) getBarLen()))) + paddingLeft) - barPointWidth;
        this.f78718h.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f78716f.getLayoutParams();
        layoutParams2.width = (int) (((this.f78723p * 1.0d) / this.f78722o) * getBarLen());
        this.f78716f.setLayoutParams(layoutParams2);
    }

    public void e() {
        this.f78721n.setText(c(this.f78722o / 60) + ":" + c(this.f78722o % 60));
        d();
    }

    public int getBarLen() {
        if (this.f78724q <= 0) {
            this.f78724q = this.f78717g.getWidth();
        }
        return this.f78724q;
    }

    public int getBarPointWidth() {
        if (this.f78725r <= 0) {
            this.f78725r = this.f78718h.getWidth();
        }
        return this.f78725r;
    }

    public int getCurrentTimeByBarPoint() {
        return Math.max(0, (int) (((((((FrameLayout.LayoutParams) this.f78718h.getLayoutParams()).leftMargin - (((FrameLayout.LayoutParams) this.f78717g.getLayoutParams()).leftMargin - this.f78718h.getPaddingLeft())) + (((getBarPointWidth() - this.f78718h.getPaddingLeft()) - this.f78718h.getPaddingRight()) / 2)) * 1.0d) / getBarLen()) * this.f78722o));
    }

    public int getLayoutId() {
        return R.layout.f44207hh;
    }

    public int getVideoTotalTime() {
        return this.f78722o;
    }

    public int getmPosition() {
        return this.f78723p;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        this.f78724q = 0;
        if (i16 != this.f78728u || i17 != this.f78729v || i18 != this.f78730w || i19 != this.f78731x) {
            d();
        }
        this.f78728u = i16;
        this.f78729v = i17;
        this.f78730w = i18;
        this.f78731x = i19;
    }

    public void setIplaySeekCallback(i1 i1Var) {
        this.f78714d = i1Var;
    }

    public void setIsPlay(boolean z16) {
        if (z16) {
            this.f78719i.setImageResource(R.raw.media_player_pause_btn);
        } else {
            this.f78719i.setImageResource(R.raw.media_player_play_btn);
        }
    }

    public void setOnPlayButtonClickListener(View.OnClickListener onClickListener) {
        this.f78719i.setOnClickListener(onClickListener);
    }

    public void setVideoTotalTime(int i16) {
        this.f78722o = i16;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            post(new c(this));
        } else {
            e();
        }
    }

    public AdVideoPlayerLoadingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78714d = null;
        this.f78715e = null;
        this.f78717g = null;
        this.f78718h = null;
        this.f78719i = null;
        this.f78722o = 0;
        this.f78723p = 0;
        this.f78724q = 0;
        this.f78725r = 0;
        this.f78726s = false;
        this.f78727t = 0.0f;
        this.f78728u = -1;
        this.f78729v = -1;
        this.f78730w = -1;
        this.f78731x = -1;
        b();
    }

    public AdVideoPlayerLoadingBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f78714d = null;
        this.f78715e = null;
        this.f78717g = null;
        this.f78718h = null;
        this.f78719i = null;
        this.f78722o = 0;
        this.f78723p = 0;
        this.f78724q = 0;
        this.f78725r = 0;
        this.f78726s = false;
        this.f78727t = 0.0f;
        this.f78728u = -1;
        this.f78729v = -1;
        this.f78730w = -1;
        this.f78731x = -1;
        b();
    }
}
