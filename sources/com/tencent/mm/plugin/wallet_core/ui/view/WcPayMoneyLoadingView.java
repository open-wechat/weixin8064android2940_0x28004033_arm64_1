package com.tencent.mm.plugin.wallet_core.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import com.robinhood.ticker.TickerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxpay.j;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.r1;
import is4.a;
import ob.i;
import xf4.l2;

/* loaded from: classes10.dex */
public class WcPayMoneyLoadingView extends FrameLayout implements x {

    /* renamed from: d, reason: collision with root package name */
    public TickerView f170718d;

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f170719e;

    /* renamed from: f, reason: collision with root package name */
    public String f170720f;

    /* renamed from: g, reason: collision with root package name */
    public String f170721g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f170722h;

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f170723i;

    public WcPayMoneyLoadingView(Context context) {
        super(context);
        this.f170720f = "";
        this.f170722h = false;
        this.f170723i = new l2(this);
        c();
    }

    public void a(boolean z16) {
        m2.j("MicroMsg.WcPayMoneyLoadingView", "hide loading pb", null);
        ProgressBar progressBar = this.f170719e;
        if (progressBar != null) {
            if (z16) {
                progressBar.setVisibility(8);
            } else {
                progressBar.setVisibility(4);
            }
        }
        removeCallbacks(this.f170723i);
    }

    public void b() {
        setVisibility(8);
        ProgressBar progressBar = this.f170719e;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        removeCallbacks(this.f170723i);
    }

    public final void c() {
        View.inflate(getContext(), R.layout.c2f, this);
        TickerView tickerView = (TickerView) findViewById(R.id.f42318jl3);
        this.f170718d = tickerView;
        tickerView.setCharacterLists("0123456789");
    }

    public final void d(AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j.f178373l, i16, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 15.0f);
        int color = typedArrayObtainStyledAttributes.getColor(1, -16777216);
        int integer = typedArrayObtainStyledAttributes.getInteger(3, 4);
        typedArrayObtainStyledAttributes.getInteger(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        setTextSize(dimension);
        setTextColor(color);
        setTypeface(r1.H(getContext(), integer));
    }

    public void e(String str, boolean z16) {
        f(str, z16, false, true);
    }

    public void f(String str, boolean z16, boolean z17, boolean z18) {
        if (str == null) {
            return;
        }
        if (z17) {
            this.f170722h = true;
        }
        if (x8.K0(this.f170721g)) {
            setFirstMoney(str);
            if (z16) {
                removeCallbacks(this.f170723i);
                return;
            }
            return;
        }
        if (z18) {
            setNewMoney(str);
        } else {
            g(str, false);
        }
    }

    public void g(String str, boolean z16) {
        removeCallbacks(this.f170723i);
        if (z16) {
            this.f170719e.setVisibility(8);
        } else {
            this.f170719e.setVisibility(4);
        }
        if (this.f170721g.length() != str.length()) {
            this.f170718d.setAnimationDuration(800L);
        } else {
            this.f170718d.setAnimationDuration(500L);
        }
        if (x8.F(str, 0.0d) > x8.F(this.f170721g, 0.0d)) {
            this.f170718d.setPreferredScrollingDirection(i.DOWN);
        } else {
            this.f170718d.setPreferredScrollingDirection(i.UP);
        }
        boolean z17 = this.f170722h;
        if (x8.K0(this.f170721g)) {
            z17 = false;
        }
        this.f170718d.d(this.f170720f + str, z17);
    }

    @l0(m.ON_DESTROY)
    public void onActivityDestroy() {
        removeCallbacks(this.f170723i);
    }

    public void setAnimationDuration(long j16) {
        this.f170718d.setAnimationDuration(j16);
    }

    public void setFirstMoney(String str) {
        this.f170721g = str;
        if (!x8.K0(str)) {
            this.f170718d.d(this.f170720f + str, false);
        }
        postDelayed(this.f170723i, 500L);
    }

    public void setLoadingPb(ProgressBar progressBar) {
        this.f170719e = progressBar;
    }

    public void setMoney(String str) {
        e(str, false);
    }

    public void setNewMoney(String str) {
        g(str, true);
    }

    public void setPrefixSymbol(String str) {
        this.f170720f = str;
    }

    public void setProgressBarStyle(int i16) {
        if (i16 == 0) {
            this.f170719e.setIndeterminateDrawable(getResources().getDrawable(R.drawable.avk));
        } else {
            this.f170719e.setIndeterminateDrawable(getResources().getDrawable(R.drawable.avh));
        }
    }

    public void setTextColor(int i16) {
        this.f170718d.setTextColor(i16);
    }

    public void setTextSize(float f16) {
        float fQ = a.q(a3.f181960a);
        if (oj.M(fQ, a.u(a3.f181960a)) || oj.M(fQ, a.v(a3.f181960a))) {
            fQ = a.t(a3.f181960a);
        }
        this.f170718d.setTextSize(f16 * fQ);
    }

    public void setTextSizeNotScaled(float f16) {
        this.f170718d.setTextSize(f16);
    }

    public void setTypeface(Typeface typeface) {
        this.f170718d.setTypeface(typeface);
    }

    public WcPayMoneyLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f170720f = "";
        this.f170722h = false;
        this.f170723i = new l2(this);
        c();
        d(attributeSet, -1);
    }

    public WcPayMoneyLoadingView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f170720f = "";
        this.f170722h = false;
        this.f170723i = new l2(this);
        c();
        d(attributeSet, i16);
    }
}
