package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import s05.a;

/* loaded from: classes7.dex */
public class AnimImageView extends TextView {

    /* renamed from: d, reason: collision with root package name */
    public boolean f185623d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f185624e;

    /* renamed from: f, reason: collision with root package name */
    public int f185625f;

    /* renamed from: g, reason: collision with root package name */
    public AlphaAnimation f185626g;

    /* renamed from: h, reason: collision with root package name */
    public AnimationDrawable f185627h;

    /* renamed from: i, reason: collision with root package name */
    public AnimationDrawable f185628i;

    /* renamed from: m, reason: collision with root package name */
    public AnimationDrawable f185629m;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f185630n;

    public AnimImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185623d = false;
        this.f185624e = false;
        this.f185625f = 1;
        this.f185630n = false;
    }

    public final void a() throws Resources.NotFoundException {
        if (this.f185630n) {
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.1f, 1.0f);
        this.f185626g = alphaAnimation;
        alphaAnimation.setDuration(1000L);
        this.f185626g.setRepeatCount(-1);
        this.f185626g.setRepeatMode(2);
        this.f185627h = new a();
        Drawable drawableD = lk.d(getContext(), R.attr.f34982bn);
        drawableD.setBounds(0, 0, drawableD.getIntrinsicWidth(), drawableD.getIntrinsicHeight());
        this.f185627h.addFrame(drawableD, 300);
        Drawable drawableD2 = lk.d(getContext(), R.attr.f34983bo);
        drawableD2.setBounds(0, 0, drawableD2.getIntrinsicWidth(), drawableD2.getIntrinsicHeight());
        this.f185627h.addFrame(drawableD2, 300);
        Drawable drawableD3 = lk.d(getContext(), R.attr.f34984bp);
        drawableD3.setBounds(0, 0, drawableD3.getIntrinsicWidth(), drawableD3.getIntrinsicHeight());
        this.f185627h.addFrame(drawableD3, 300);
        this.f185627h.setOneShot(false);
        this.f185627h.setVisible(true, true);
        this.f185628i = new a();
        Drawable drawable = getResources().getDrawable(R.raw.chatto_voice_playing_f1);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f185628i.addFrame(drawable, 300);
        Drawable drawable2 = getResources().getDrawable(R.raw.chatto_voice_playing_f2);
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        this.f185628i.addFrame(drawable2, 300);
        Drawable drawable3 = getResources().getDrawable(R.raw.chatto_voice_playing_f3);
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
        this.f185628i.addFrame(drawable3, 300);
        this.f185628i.setOneShot(false);
        this.f185628i.setVisible(true, true);
        this.f185629m = new a();
        Drawable drawableE = gk.e(getContext(), R.raw.chatto_voice_playing_f1, getResources().getColor(R.color.FG_0));
        drawableE.setBounds(0, 0, drawableE.getIntrinsicWidth(), drawableE.getIntrinsicHeight());
        this.f185629m.addFrame(drawableE, 300);
        Drawable drawableE2 = gk.e(getContext(), R.raw.chatto_voice_playing_f2, getResources().getColor(R.color.FG_0));
        drawableE2.setBounds(0, 0, drawableE2.getIntrinsicWidth(), drawableE2.getIntrinsicHeight());
        this.f185629m.addFrame(drawableE2, 300);
        Drawable drawableE3 = gk.e(getContext(), R.raw.chatto_voice_playing_f3, getResources().getColor(R.color.FG_0));
        drawableE3.setBounds(0, 0, drawableE3.getIntrinsicWidth(), drawableE3.getIntrinsicHeight());
        this.f185629m.addFrame(drawableE3, 300);
        this.f185629m.setOneShot(false);
        this.f185629m.setVisible(true, true);
        this.f185630n = true;
    }

    public void b() throws Resources.NotFoundException {
        a();
        int i16 = this.f185625f;
        if (i16 == 0) {
            if (this.f185624e) {
                setBackgroundDrawable(is4.a.i(getContext(), R.drawable.f37983mh));
            } else {
                setBackgroundDrawable(is4.a.i(getContext(), R.drawable.o_));
            }
            setAnimation(this.f185626g);
            this.f185626g.startNow();
            return;
        }
        if (i16 == 1) {
            if (this.f185623d) {
                return;
            }
            this.f185623d = true;
            if (this.f185624e) {
                setCompoundDrawablesWithIntrinsicBounds(this.f185627h, (Drawable) null, (Drawable) null, (Drawable) null);
                this.f185627h.stop();
                this.f185627h.start();
                return;
            } else {
                setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.f185628i, (Drawable) null);
                this.f185628i.stop();
                this.f185628i.start();
                return;
            }
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return;
            }
        } else if (this.f185624e) {
            setBackgroundResource(R.color.f35602gk);
        } else {
            setBackgroundResource(R.color.f35603gl);
        }
        if (this.f185623d) {
            return;
        }
        this.f185623d = true;
        if (this.f185624e) {
            setCompoundDrawablesWithIntrinsicBounds(this.f185627h, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f185627h.stop();
            this.f185627h.start();
        } else {
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.f185629m, (Drawable) null);
            this.f185629m.stop();
            this.f185629m.start();
        }
    }

    public void c() throws Resources.NotFoundException {
        a();
        AlphaAnimation alphaAnimation = this.f185626g;
        if (alphaAnimation != null && alphaAnimation.isInitialized()) {
            setAnimation(null);
        }
        int i16 = this.f185625f;
        if (i16 == 1 || i16 == 2 || i16 == 3) {
            this.f185623d = false;
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f185627h.stop();
            this.f185628i.stop();
            this.f185629m.stop();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int getBaseline() {
        try {
            return super.getBaseline();
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (Throwable unused) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        try {
            super.onMeasure(i16, i17);
        } catch (Throwable unused) {
        }
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        try {
            return super.onPreDraw();
        } catch (Throwable unused) {
            return true;
        }
    }

    public void setCustomDuration(int i16) {
        AnimationDrawable animationDrawable = this.f185627h;
        if (animationDrawable != null) {
            ((a) animationDrawable).a(i16);
        }
        AnimationDrawable animationDrawable2 = this.f185628i;
        if (animationDrawable2 != null) {
            ((a) animationDrawable2).a(i16);
        }
    }

    public void setFromGroup(boolean z16) {
    }

    public void setFromVoice(boolean z16) {
        this.f185624e = z16;
    }

    public void setType(int i16) {
        this.f185625f = i16;
        if (this.f185624e) {
            if (i16 == 2) {
                setBackgroundResource(R.color.f35602gk);
                return;
            } else if (i16 == 3) {
                setBackgroundDrawable(null);
                return;
            } else {
                setBackgroundDrawable(is4.a.i(getContext(), R.drawable.f37983mh));
                return;
            }
        }
        if (i16 == 2) {
            setBackgroundResource(R.color.f35603gl);
        } else if (i16 == 3) {
            setBackgroundDrawable(null);
        } else {
            setBackgroundDrawable(is4.a.i(getContext(), R.drawable.o_));
        }
    }

    public AnimImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185623d = false;
        this.f185624e = false;
        this.f185625f = 1;
        this.f185630n = false;
    }
}
