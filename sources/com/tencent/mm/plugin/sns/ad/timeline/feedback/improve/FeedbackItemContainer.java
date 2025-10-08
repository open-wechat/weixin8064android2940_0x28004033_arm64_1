package com.tencent.mm.plugin.sns.ad.timeline.feedback.improve;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ou3.a;
import ou3.b;
import ou3.c;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u00a2\u0006\u0004\b\r\u0010\u0010J\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\b\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackItemContainer;", "Landroid/widget/FrameLayout;", "", "getDefaultPanelWidth", "i", "Loh5/g;", "getMScreenWidth", "()I", "mScreenWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ou3/a", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FeedbackItemContainer extends FrameLayout {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f153468s = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int f153469d;

    /* renamed from: e, reason: collision with root package name */
    public final int f153470e;

    /* renamed from: f, reason: collision with root package name */
    public final int f153471f;

    /* renamed from: g, reason: collision with root package name */
    public final int f153472g;

    /* renamed from: h, reason: collision with root package name */
    public final List f153473h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g mScreenWidth;

    /* renamed from: m, reason: collision with root package name */
    public a f153475m;

    /* renamed from: n, reason: collision with root package name */
    public int f153476n;

    /* renamed from: o, reason: collision with root package name */
    public int f153477o;

    /* renamed from: p, reason: collision with root package name */
    public int f153478p;

    /* renamed from: q, reason: collision with root package name */
    public int f153479q;

    /* renamed from: r, reason: collision with root package name */
    public final b f153480r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackItemContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final int getMScreenWidth() {
        SnsMethodCalculate.markStartTimeMs("getMScreenWidth", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
        int iIntValue = ((Number) ((n) this.mScreenWidth).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getMScreenWidth", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
        return iIntValue;
    }

    public final int getDefaultPanelWidth() {
        SnsMethodCalculate.markStartTimeMs("getDefaultPanelWidth", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
        int iMin = Math.min(this.f153472g, getMScreenWidth() - (this.f153470e * 2));
        SnsMethodCalculate.markEndTimeMs("getDefaultPanelWidth", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
        return iMin;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
        super.onLayout(z16, i16, i17, i18, i19);
        SnsMethodCalculate.markStartTimeMs("layoutItemList", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
        Iterator it = ((ArrayList) this.f153473h).iterator();
        int i26 = 0;
        while (it.hasNext()) {
            TextView textView = (TextView) it.next();
            int i27 = i26 % 2;
            int i28 = this.f153471f;
            int i29 = this.f153469d;
            if (i27 == 0) {
                int i36 = this.f153477o;
                int i37 = (i26 / 2) * (i28 + i36);
                textView.layout(i29, i37, this.f153476n + i29, i36 + i37);
            } else {
                int i38 = this.f153476n;
                int i39 = i29 + i38 + i28;
                int i46 = this.f153477o;
                int i47 = (i26 / 2) * (i28 + i46);
                textView.layout(i39, i47, i38 + i39, i46 + i47);
            }
            i26++;
        }
        SnsMethodCalculate.markEndTimeMs("layoutItemList", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
        super.onMeasure(i16, i17);
        SnsMethodCalculate.markStartTimeMs("measureItemList", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
        List list = this.f153473h;
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int measuredWidth = 0;
        int measuredHeight = 0;
        while (it.hasNext()) {
            TextView textView = (TextView) it.next();
            if (textView.getMeasuredWidth() > measuredWidth) {
                measuredWidth = textView.getMeasuredWidth();
            }
            if (textView.getMeasuredHeight() > measuredHeight) {
                measuredHeight = textView.getMeasuredHeight();
            }
        }
        int mScreenWidth = getMScreenWidth() - (this.f153470e * 2);
        int i18 = this.f153469d;
        int i19 = i18 * 2;
        int i26 = this.f153471f;
        int i27 = ((mScreenWidth - i19) - i26) / 2;
        int i28 = ((this.f153472g - i19) - i26) / 2;
        if (i28 > i27) {
            i28 = i27;
        }
        if (measuredWidth > i27) {
            measuredWidth = i27;
        } else if (measuredWidth < i28) {
            measuredWidth = i28;
        }
        this.f153476n = measuredWidth;
        this.f153477o = measuredHeight;
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            TextView textView2 = (TextView) it5.next();
            int i29 = textView2.getLayoutParams().width;
            int i36 = textView2.getLayoutParams().height;
            if (textView2.getLayoutParams().width != this.f153476n || textView2.getLayoutParams().height != this.f153477o) {
                ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                layoutParams.width = this.f153476n;
                layoutParams.height = this.f153477o;
                textView2.setLayoutParams(layoutParams);
            }
        }
        SnsMethodCalculate.markEndTimeMs("measureItemList", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
        int size = (((ArrayList) list).size() / 2) + (((ArrayList) list).size() % 2);
        this.f153478p = (this.f153476n * 2) + (i18 * 2) + i26;
        int i37 = this.f153477o * size;
        int i38 = size - 1;
        this.f153479q = i37 + (i38 > 0 ? i38 * i26 : 0);
        if (getLayoutParams().width != this.f153478p || getLayoutParams().height != this.f153479q) {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            layoutParams2.width = this.f153478p;
            layoutParams2.height = this.f153479q;
            setLayoutParams(layoutParams2);
        }
        setMeasuredDimension(this.f153478p, this.f153479q);
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackItemContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f153469d = er3.b.a(16);
        this.f153470e = er3.b.a(16);
        this.f153471f = er3.b.a(8);
        this.f153472g = er3.b.a(km.f31538e);
        this.f153473h = new ArrayList();
        this.mScreenWidth = h.a(new c(this));
        this.f153480r = new b(this);
    }
}
