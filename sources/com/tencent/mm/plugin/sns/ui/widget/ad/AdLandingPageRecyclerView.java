package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/widget/ad/AdLandingPageRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class AdLandingPageRecyclerView extends RecyclerView {
    public int U1;
    public boolean V1;
    public boolean W1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLandingPageRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.d(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.AdLandingPageRecyclerView");
        kotlin.jvm.internal.o.g(canvas, "canvas");
        try {
            super.dispatchDraw(canvas);
        } catch (Exception e16) {
            if (this.U1 < 10) {
                if (!this.V1) {
                    this.V1 = true;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, 18);
                }
                m2.s("AdLandingPageRecyclerView", "dispatchDraw, exp=" + Log.getStackTraceString(e16) + ", crashNum=" + this.U1, null);
            } else if (!this.W1) {
                m2.e("AdLandingPageRecyclerView", "dispatchDraw, exp=" + e16 + ", crashNum=" + this.U1, null);
                this.W1 = true;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, 19);
            }
            this.U1++;
        }
        SnsMethodCalculate.markEndTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.AdLandingPageRecyclerView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLandingPageRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.d(context);
    }
}
