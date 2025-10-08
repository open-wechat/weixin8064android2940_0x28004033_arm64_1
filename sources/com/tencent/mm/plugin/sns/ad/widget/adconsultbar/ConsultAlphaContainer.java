package com.tencent.mm.plugin.sns.ad.widget.adconsultbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import g4.w1;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/adconsultbar/ConsultAlphaContainer;", "Landroid/widget/FrameLayout;", "", "pressed", "Loh5/f0;", "setPressed", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ConsultAlphaContainer extends FrameLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultAlphaContainer(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }

    @Override // android.view.View
    public void setPressed(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setPressed", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.ConsultAlphaContainer");
        super.setPressed(z16);
        if (z16) {
            w1 w1Var = new w1(this);
            while (w1Var.hasNext()) {
                View view = (View) w1Var.next();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Float.valueOf(0.5f));
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adconsultbar/ConsultAlphaContainer", "setPressed", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                a.f(view, "com/tencent/mm/plugin/sns/ad/widget/adconsultbar/ConsultAlphaContainer", "setPressed", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        } else {
            w1 w1Var2 = new w1(this);
            while (w1Var2.hasNext()) {
                View view2 = (View) w1Var2.next();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adconsultbar/ConsultAlphaContainer", "setPressed", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                a.f(view2, "com/tencent/mm/plugin/sns/ad/widget/adconsultbar/ConsultAlphaContainer", "setPressed", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        SnsMethodCalculate.markEndTimeMs("setPressed", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.ConsultAlphaContainer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultAlphaContainer(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }
}
