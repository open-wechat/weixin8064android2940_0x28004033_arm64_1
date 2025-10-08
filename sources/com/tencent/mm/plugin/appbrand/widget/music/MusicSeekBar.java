package com.tencent.mm.plugin.appbrand.widget.music;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import je1.a;
import je1.b;
import je1.c;
import je1.d;

/* loaded from: classes9.dex */
public class MusicSeekBar extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f86498d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f86499e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f86500f;

    /* renamed from: g, reason: collision with root package name */
    public SeekBar f86501g;

    /* renamed from: h, reason: collision with root package name */
    public ValueAnimator f86502h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f86503i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f86504m;

    /* renamed from: n, reason: collision with root package name */
    public d f86505n;

    /* renamed from: o, reason: collision with root package name */
    public Drawable f86506o;

    /* renamed from: p, reason: collision with root package name */
    public c f86507p;

    public MusicSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static String b(int i16) {
        StringBuilder sb6 = new StringBuilder();
        long j16 = i16 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        long jFloor = (long) Math.floor((i16 % CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL) / 1000);
        if (j16 < 10) {
            sb6.append("0");
        }
        sb6.append(j16 + ":");
        if (jFloor < 10) {
            sb6.append("0");
        }
        sb6.append(jFloor);
        return sb6.toString();
    }

    public void a(boolean z16) {
        if (this.f86502h == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            this.f86502h = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setTarget(this.f86501g);
            this.f86502h.setRepeatCount(100);
            this.f86502h.setDuration(5000L);
            this.f86502h.setInterpolator(new LinearInterpolator());
            this.f86502h.addUpdateListener(new b(this));
        }
        this.f86504m = z16;
        if (z16) {
            this.f86502h.start();
        } else {
            this.f86502h.cancel();
            this.f86501g.setThumb(this.f86506o);
        }
    }

    public void setColor(int i16) {
        this.f86499e.setTextColor(i16);
        this.f86500f.setTextColor(i16);
        this.f86501g.getProgressDrawable().setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
        this.f86501g.getThumb().setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
        this.f86506o.setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
        this.f86505n.setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
    }

    public void setMaxProgress(int i16) {
        this.f86500f.setText(b(i16));
        this.f86501g.setMax(i16);
    }

    public void setOnSeekBarChange(c cVar) {
        this.f86507p = cVar;
    }

    public void setProgress(int i16) {
        if (this.f86504m || this.f86503i) {
            return;
        }
        this.f86499e.setText(b(i16));
        this.f86501g.setProgress(i16);
    }

    public MusicSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f86503i = false;
        this.f86504m = false;
        this.f86498d = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c5f, this);
        this.f86499e = (TextView) viewInflate.findViewById(R.id.f40630co3);
        this.f86500f = (TextView) viewInflate.findViewById(R.id.dgl);
        this.f86501g = (SeekBar) viewInflate.findViewById(R.id.mhc);
        this.f86499e.setText("00:00");
        this.f86500f.setText("--:--");
        this.f86505n = new d(getResources().getDrawable(R.drawable.cbs));
        this.f86506o = getResources().getDrawable(R.drawable.asb);
        this.f86501g.setOnSeekBarChangeListener(new a(this));
    }
}
