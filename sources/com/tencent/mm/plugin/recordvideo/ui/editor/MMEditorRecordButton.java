package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import hj3.n1;
import hj3.o1;
import hj3.p1;
import hj3.r1;
import hj3.s1;
import hj3.t1;
import hj3.u1;

/* loaded from: classes13.dex */
public class MMEditorRecordButton extends FrameLayout {
    public static final int B = ViewConfiguration.getTapTimeout();
    public static final float C = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.by) / a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36543dn);
    public final Runnable A;

    /* renamed from: d, reason: collision with root package name */
    public long f146791d;

    /* renamed from: e, reason: collision with root package name */
    public View f146792e;

    /* renamed from: f, reason: collision with root package name */
    public View f146793f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f146794g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f146795h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f146796i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f146797m;

    /* renamed from: n, reason: collision with root package name */
    public ViewPropertyAnimator f146798n;

    /* renamed from: o, reason: collision with root package name */
    public ValueAnimator f146799o;

    /* renamed from: p, reason: collision with root package name */
    public ViewPropertyAnimator f146800p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f146801q;

    /* renamed from: r, reason: collision with root package name */
    public int f146802r;

    /* renamed from: s, reason: collision with root package name */
    public int f146803s;

    /* renamed from: t, reason: collision with root package name */
    public Drawable f146804t;

    /* renamed from: u, reason: collision with root package name */
    public Drawable f146805u;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f146806v;

    /* renamed from: w, reason: collision with root package name */
    public float f146807w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f146808x;

    /* renamed from: y, reason: collision with root package name */
    public final q3 f146809y;

    /* renamed from: z, reason: collision with root package name */
    public final Runnable f146810z;

    public MMEditorRecordButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f146791d = -1L;
        this.f146795h = false;
        this.f146796i = false;
        this.f146797m = false;
        this.f146801q = false;
        this.f146807w = -1.0f;
        this.f146808x = true;
        this.f146809y = new q3(Looper.getMainLooper());
        this.f146810z = new o1(this);
        this.A = new p1(this);
        b();
    }

    public final void b() {
        m2.j("MicroMsg.MMSightRecordButton", "init, longPressTimeout: %s, tapTimeout: %s", 500, Integer.valueOf(B));
        this.f146804t = getContext().getResources().getDrawable(R.drawable.ap7);
        this.f146805u = getContext().getResources().getDrawable(R.drawable.ap8);
        this.f146806v = gk.e(getContext(), R.raw.icons_filled_mike, getResources().getColor(R.color.f35367a7));
        this.f146802r = Color.parseColor("#FFDDDDDD");
        this.f146803s = Color.parseColor("#4CFA9D3B");
        ad.b(getContext()).inflate(R.layout.c1r, (ViewGroup) this, true);
        this.f146794g = (ImageView) findViewById(R.id.hd6);
        this.f146792e = findViewById(R.id.f41791hd2);
        this.f146793f = findViewById(R.id.kn_);
        this.f146794g.setImageDrawable(this.f146806v);
        this.f146792e.setBackground(this.f146804t);
        this.f146793f.setBackground(this.f146805u);
        this.f146808x = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.ui.editor.MMEditorRecordButton.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setErrorPressCallback(r1 r1Var) {
    }

    public void setHighLightOuter(int i16) {
        this.f146803s = i16;
        Drawable drawable = this.f146805u;
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i16);
        }
    }

    public void setInnerColor(int i16) {
        Drawable drawable = this.f146804t;
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i16);
        }
    }

    public void setLongPressCallback(s1 s1Var) {
    }

    public void setLongPressScrollCallback(t1 t1Var) {
    }

    public void setSimpleTapCallback(u1 u1Var) {
    }

    public void setTouchEnable(boolean z16) {
        m2.j("MicroMsg.MMSightRecordButton", "setTouchEnable: %s", Boolean.valueOf(z16));
        this.f146808x = z16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        m2.j("MicroMsg.MMSightRecordButton", "setVisibility, isAnimating: %s", Boolean.valueOf(this.f146797m));
        if (this.f146797m) {
            postDelayed(new n1(this, i16), 150L);
        } else {
            super.setVisibility(i16);
        }
    }

    public MMEditorRecordButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f146791d = -1L;
        this.f146795h = false;
        this.f146796i = false;
        this.f146797m = false;
        this.f146801q = false;
        this.f146807w = -1.0f;
        this.f146808x = true;
        this.f146809y = new q3(Looper.getMainLooper());
        this.f146810z = new o1(this);
        this.A = new p1(this);
        b();
    }
}
