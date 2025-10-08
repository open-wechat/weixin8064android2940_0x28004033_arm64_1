package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.EndMaskView;

/* loaded from: classes4.dex */
public class LoadingMoreView extends LinearLayout {

    /* renamed from: d */
    public final Context f156591d;

    /* renamed from: e */
    public ImageView f156592e;

    /* renamed from: f */
    public LinearLayout f156593f;

    /* renamed from: g */
    public EndMaskView f156594g;

    /* renamed from: h */
    public final Animation f156595h;

    public LoadingMoreView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156595h = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        this.f156591d = context;
        a();
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
        View viewInflate = LayoutInflater.from(this.f156591d).inflate(R.layout.csv, (ViewGroup) this, true);
        this.f156592e = (ImageView) findViewById(R.id.qn);
        this.f156593f = (LinearLayout) viewInflate.findViewById(R.id.im9);
        this.f156594g = (EndMaskView) viewInflate.findViewById(R.id.qij);
        this.f156593f.setVisibility(0);
        this.f156594g.setVisibility(8);
        Animation animation = this.f156595h;
        animation.setDuration(1000L);
        animation.setRepeatCount(-1);
        animation.setInterpolator(new LinearInterpolator());
        this.f156592e.startAnimation(animation);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
    }

    public void b(int i16, String tipsText) {
        SnsMethodCalculate.markStartTimeMs("onIsRecent", "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
        this.f156593f.setVisibility(8);
        if (com.tencent.mm.sdk.platformtools.x8.K0(tipsText)) {
            this.f156594g.setVisibility(0);
            this.f156594g.b();
        } else {
            this.f156594g.setVisibility(0);
            EndMaskView endMaskView = this.f156594g;
            endMaskView.getClass();
            kotlin.jvm.internal.o.g(tipsText, "tipsText");
            TextView textView = endMaskView.f185049d;
            textView.setText(tipsText);
            textView.setVisibility(0);
            endMaskView.f185051f.setVisibility(8);
            endMaskView.f185050e.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("onIsRecent", "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("startLoadingAnimation", "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
        Animation animation = this.f156595h;
        animation.cancel();
        animation.reset();
        this.f156592e.startAnimation(animation);
        SnsMethodCalculate.markEndTimeMs("startLoadingAnimation", "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
    }

    public LoadingMoreView(Context context) {
        super(context);
        this.f156595h = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        this.f156591d = context;
        a();
    }
}
