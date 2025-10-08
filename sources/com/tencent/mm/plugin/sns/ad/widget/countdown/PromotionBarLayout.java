package com.tencent.mm.plugin.sns.ad.widget.countdown;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv3.e0;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import nv3.a;
import nv3.d;
import nv3.e;
import pw3.p;
import r75.a0;

/* loaded from: classes4.dex */
public class PromotionBarLayout extends RelativeLayout implements d, a0 {

    /* renamed from: d, reason: collision with root package name */
    public View f153752d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f153753e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f153754f;

    /* renamed from: g, reason: collision with root package name */
    public e f153755g;

    /* renamed from: h, reason: collision with root package name */
    public a f153756h;

    public PromotionBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // nv3.d
    public void a(long j16, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("onCountDownTimeChanged", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
        if (j16 <= 0) {
            try {
                setVisibility(8);
            } catch (Throwable unused) {
            }
        }
        KeyEvent.Callback callback = this.f153752d;
        if (callback instanceof d) {
            ((d) callback).a(j16, e0Var);
        }
        SnsMethodCalculate.markEndTimeMs("onCountDownTimeChanged", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
    }

    public void b(e eVar) {
        SnsMethodCalculate.markStartTimeMs("startCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
        try {
            m2.j("PromotionBarLayout", "startCountDown", null);
            if (!isAttachedToWindow()) {
                m2.e("PromotionBarLayout", "startCountDown, !isAttachedToWindow", null);
            }
            a aVar = this.f153756h;
            if (aVar != null) {
                aVar.a(eVar);
            }
            this.f153755g = eVar;
        } catch (Throwable th6) {
            m2.e("PromotionBarLayout", "startCountDown, exp=" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("startCountDown", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
    }

    @Override // nv3.d
    public e getCountDownVM() {
        SnsMethodCalculate.markStartTimeMs("getCountDownVM", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
        e eVar = this.f153755g;
        SnsMethodCalculate.markEndTimeMs("getCountDownVM", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
        return eVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
        super.onDetachedFromWindow();
        try {
            m2.j("PromotionBarLayout", "onDetachedFromWindow", null);
            a aVar = this.f153756h;
            if (aVar != null) {
                aVar.b(this.f153755g);
            }
        } catch (Throwable th6) {
            m2.e("PromotionBarLayout", "onDetachedFromWindow, exp=" + th6, null);
            p.c("PromotionBarLayout, stopCountDown", new RuntimeException("stopCountDown"));
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
        super.onFinishInflate();
        try {
            m2.j("PromotionBarLayout", "onFinishInflate", null);
            this.f153756h = new a(this);
            this.f153752d = findViewById(R.id.f39403km);
            this.f153753e = (TextView) findViewById(R.id.f39404kn);
            this.f153754f = (TextView) findViewById(R.id.n2b);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
    }

    public void setPromotionalPrice(String str) {
        SnsMethodCalculate.markStartTimeMs("setPromotionalPrice", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
        if (this.f153753e != null && !TextUtils.isEmpty(str)) {
            this.f153753e.setText(str);
            TextView textView = this.f153753e;
            SnsMethodCalculate.markStartTimeMs("setViewWeChatSansTypeface", "com.tencent.mm.plugin.sns.ad.utils.ViewUtils");
            if (textView != null) {
                try {
                    if (y0.f18360a == null) {
                        y0.f18360a = Typeface.createFromAsset(a3.f181960a.getAssets(), "fonts/WeChatSansStd-Medium.ttf");
                    }
                    if (y0.f18360a != null) {
                        Typeface typeface = textView.getTypeface();
                        Typeface typeface2 = y0.f18360a;
                        if (typeface != typeface2) {
                            textView.setTypeface(typeface2);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            SnsMethodCalculate.markEndTimeMs("setViewWeChatSansTypeface", "com.tencent.mm.plugin.sns.ad.utils.ViewUtils");
        }
        SnsMethodCalculate.markEndTimeMs("setPromotionalPrice", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
    }

    public void setRightTitle(String str) {
        SnsMethodCalculate.markStartTimeMs("setRightTitle", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
        TextView textView = this.f153754f;
        if (textView != null) {
            textView.setText(str);
        }
        SnsMethodCalculate.markEndTimeMs("setRightTitle", "com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout");
    }

    public PromotionBarLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
