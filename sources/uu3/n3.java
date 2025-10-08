package uu3;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n3 extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f375937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(Context context, d3 d3Var) {
        super(context);
        this.f375937d = d3Var;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createMainElement$layout$1");
        if (this.f375937d.h() >= 101) {
            SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createMainElement$layout$1");
            return true;
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createMainElement$layout$1");
        return zOnInterceptTouchEvent;
    }
}
