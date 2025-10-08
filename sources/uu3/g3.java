package uu3;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class g3 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final int f375798a;

    public g3(int i16) {
        this.f375798a = i16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        SnsMethodCalculate.markStartTimeMs("getOutline", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$RoundCornerOutlineProvider");
        Rect rect = new Rect(0, 0, view != null ? view.getMeasuredWidth() : 0, view != null ? view.getMeasuredHeight() : 0);
        if (outline != null) {
            outline.setRoundRect(rect, this.f375798a);
        }
        SnsMethodCalculate.markEndTimeMs("getOutline", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$RoundCornerOutlineProvider");
    }
}
