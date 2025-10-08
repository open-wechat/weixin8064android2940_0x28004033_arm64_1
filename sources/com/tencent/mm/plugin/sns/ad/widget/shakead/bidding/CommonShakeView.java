package com.tencent.mm.plugin.sns.ad.widget.shakead.bidding;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.a0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import er3.b;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/shakead/bidding/CommonShakeView;", "Landroid/widget/FrameLayout;", "", "isShakable", "Loh5/f0;", "setDebugTipColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class CommonShakeView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f154090d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonShakeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void setDebugTipColor(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setDebugTipColor", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeView");
        if (z16) {
            TextView textView = this.f154090d;
            if (textView != null) {
                textView.setTextColor(-65536);
            }
        } else {
            TextView textView2 = this.f154090d;
            if (textView2 != null) {
                textView2.setTextColor(a.d(getContext(), R.color.adh));
            }
        }
        SnsMethodCalculate.markEndTimeMs("setDebugTipColor", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonShakeView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeView");
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        SnsMethodCalculate.markStartTimeMs("getCommonShakeView", "com.tencent.mm.plugin.sns.ad.improve.layout.builder.AdCommBizLayoutBuilder");
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2, null);
        er3.a.l();
        if (appCompatTextView.getLayoutParams() == null) {
            er3.a.l();
            appCompatTextView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        } else {
            ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
            layoutParams.width = -2;
            appCompatTextView.setLayoutParams(layoutParams);
        }
        er3.a.i();
        if (appCompatTextView.getLayoutParams() == null) {
            er3.a.l();
            appCompatTextView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -1));
        } else {
            ViewGroup.LayoutParams layoutParams2 = appCompatTextView.getLayoutParams();
            layoutParams2.height = -1;
            appCompatTextView.setLayoutParams(layoutParams2);
        }
        int iA = b.a(10);
        ViewGroup.LayoutParams layoutParams3 = appCompatTextView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = iA;
        }
        int iA2 = b.a(10);
        ViewGroup.LayoutParams layoutParams4 = appCompatTextView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.rightMargin = iA2;
        }
        appCompatTextView.setGravity(er3.a.d());
        appCompatTextView.setTextSize(0, b.a(12));
        appCompatTextView.setTextColor(a.d(appCompatTextView.getContext(), R.color.adh));
        String string = appCompatTextView.getContext().getString(R.string.f48940ls2);
        o.f(string, "getString(...)");
        appCompatTextView.setText(string);
        appCompatTextView.setIncludeFontPadding(false);
        appCompatTextView.setMaxLines(1);
        appCompatTextView.setShadowLayer(1.0f, 0.0f, 1.0f, Color.parseColor("#33000000"));
        a0.b(appCompatTextView, 5, (int) appCompatTextView.getTextSize(), 1, 0);
        Drawable drawable = context2.getResources().getDrawable(R.drawable.coc);
        if (drawable != null) {
            drawable.setBounds(0, 0, b.a(16), b.a(16));
        }
        appCompatTextView.setCompoundDrawables(drawable, null, null, null);
        appCompatTextView.setCompoundDrawablePadding(b.a(4));
        SnsMethodCalculate.markEndTimeMs("getCommonShakeView", "com.tencent.mm.plugin.sns.ad.improve.layout.builder.AdCommBizLayoutBuilder");
        this.f154090d = appCompatTextView;
        setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, Color.parseColor("#8C000000")}));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(appCompatTextView.getLayoutParams());
        layoutParams5.gravity = 1;
        addView(appCompatTextView, layoutParams5);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeView");
    }
}
