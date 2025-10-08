package com.tencent.mm.plugin.sns.ui.item.improve.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/view/ImproveVideoFrameLayout;", "Landroid/widget/FrameLayout;", "Lkotlin/Function0;", "Loh5/f0;", "d", "Ldi5/a;", "getVideoRemoveCallback", "()Ldi5/a;", "setVideoRemoveCallback", "(Ldi5/a;)V", "videoRemoveCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ImproveVideoFrameLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public a videoRemoveCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveVideoFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    public final a getVideoRemoveCallback() {
        SnsMethodCalculate.markStartTimeMs("getVideoRemoveCallback", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout");
        a aVar = this.videoRemoveCallback;
        SnsMethodCalculate.markEndTimeMs("getVideoRemoveCallback", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout");
        return aVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        SnsMethodCalculate.markStartTimeMs("removeView", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout");
        super.removeView(view);
        a aVar = this.videoRemoveCallback;
        if (aVar != null) {
            aVar.invoke();
        }
        SnsMethodCalculate.markEndTimeMs("removeView", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout");
    }

    public final void setVideoRemoveCallback(a aVar) {
        SnsMethodCalculate.markStartTimeMs("setVideoRemoveCallback", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout");
        this.videoRemoveCallback = aVar;
        SnsMethodCalculate.markEndTimeMs("setVideoRemoveCallback", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveVideoFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
