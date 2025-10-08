package com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wu3.a1;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\tB\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0011\u0010\u0014J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\u0006\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/OverScrollRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "", "isActive", "Loh5/f0;", "setActive", "", "maxDistance", "setMaxOverScrollDistance", "Lwu3/a1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnOverScrollActionListener", "getCurrentOverScrollDistance", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class OverScrollRecyclerView extends RecyclerView {
    public int U1;
    public float V1;
    public boolean W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;

    /* renamed from: a2 */
    public a1 f153493a2;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OverScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        boolean z16 = false;
        if (!this.Z1) {
            SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
            return false;
        }
        if (motionEvent != null && motionEvent.getAction() == 0) {
            z16 = true;
        }
        if (z16) {
            f1(motionEvent.getRawX());
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        return zDispatchTouchEvent;
    }

    public final void f1(float f16) {
        SnsMethodCalculate.markStartTimeMs("handleOnActionDown", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        boolean zCanScrollHorizontally = canScrollHorizontally(1);
        m2.j("OverScrollRecyclerView", "onDown, canScroll=" + zCanScrollHorizontally, null);
        this.V1 = f16;
        this.X1 = zCanScrollHorizontally;
        this.W1 = false;
        SnsMethodCalculate.markEndTimeMs("handleOnActionDown", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
    }

    public final int getCurrentOverScrollDistance() {
        SnsMethodCalculate.markStartTimeMs("getCurrentOverScrollDistance", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        int i16 = -((int) getTranslationX());
        SnsMethodCalculate.markEndTimeMs("getCurrentOverScrollDistance", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        return i16;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        boolean z16 = false;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            z16 = true;
        }
        if (z16) {
            f1(motionEvent.getRawX());
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        return zOnInterceptTouchEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0063  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setActive(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setActive", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        m2.j("OverScrollRecyclerView", "setActive, isActive=" + z16, null);
        this.Z1 = z16;
        SnsMethodCalculate.markEndTimeMs("setActive", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
    }

    public final void setMaxOverScrollDistance(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMaxOverScrollDistance", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        this.U1 = i16;
        SnsMethodCalculate.markEndTimeMs("setMaxOverScrollDistance", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
    }

    public final void setOnOverScrollActionListener(a1 listener) {
        SnsMethodCalculate.markStartTimeMs("setOnOverScrollActionListener", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        o.g(listener, "listener");
        this.f153493a2 = listener;
        SnsMethodCalculate.markEndTimeMs("setOnOverScrollActionListener", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverScrollRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.U1 = a.b(getContext(), 64);
        this.X1 = true;
        this.Z1 = true;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
        this.Y1 = ViewConfiguration.getTouchSlop();
        m2.j("OverScrollRecyclerView", "init, touchSlop=" + this.Y1, null);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView");
    }
}
