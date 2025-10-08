package com.tencent.mm.plugin.sns.ui.improve.view;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;
import kotlin.jvm.internal.i;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTouchableTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/view/MotionEvent;", "getLastTouchUpEvent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class ImproveTouchableTextView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name */
    public MotionEvent f159272g;

    public ImproveTouchableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public final MotionEvent getLastTouchUpEvent() {
        SnsMethodCalculate.markStartTimeMs("getLastTouchUpEvent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTouchableTextView");
        MotionEvent motionEvent = this.f159272g;
        SnsMethodCalculate.markEndTimeMs("getLastTouchUpEvent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTouchableTextView");
        return motionEvent;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTouchableTextView");
        if (motionEvent != null && motionEvent.getAction() == 1) {
            this.f159272g = MotionEvent.obtain(motionEvent);
            motionEvent.getRawX();
            motionEvent.getRawY();
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTouchableTextView");
        return zOnTouchEvent;
    }

    public /* synthetic */ ImproveTouchableTextView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? R.attr.textViewStyle : i16);
    }

    public ImproveTouchableTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
