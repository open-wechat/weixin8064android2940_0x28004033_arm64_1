package com.tencent.mm.plugin.sns.ad.widget.danmuview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ov3.a;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u00a2\u0006\u0004\b\t\u0010\fJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/danmuview/AdBulletScreenRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "", "getCurrentScrollX", "getCurrentScrollY", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class AdBulletScreenRecyclerView extends RecyclerView {
    public static final /* synthetic */ int W1 = 0;
    public int U1;
    public int V1;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdBulletScreenRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final int getCurrentScrollX() {
        SnsMethodCalculate.markStartTimeMs("getCurrentScrollX", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        int i16 = this.V1;
        SnsMethodCalculate.markEndTimeMs("getCurrentScrollX", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        return i16;
    }

    public final int getCurrentScrollY() {
        SnsMethodCalculate.markStartTimeMs("getCurrentScrollY", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        int i16 = this.U1;
        SnsMethodCalculate.markEndTimeMs("getCurrentScrollY", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        return i16;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBulletScreenRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        f(new a(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
    }
}
