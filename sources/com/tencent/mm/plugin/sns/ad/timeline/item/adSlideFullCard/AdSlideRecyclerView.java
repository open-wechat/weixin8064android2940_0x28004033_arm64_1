package com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import su3.u;
import su3.y;
import su3.z;
import zv3.b;
import zv3.g;

/* loaded from: classes4.dex */
public class AdSlideRecyclerView extends RecyclerView {
    public b U1;
    public long V1;
    public int W1;
    public long X1;
    public u Y1;

    public AdSlideRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.U1 = null;
        this.V1 = 0L;
        this.W1 = 0;
        this.X1 = 0L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
        if (motionEvent.getAction() == 0) {
            b bVar = this.U1;
            if (bVar != null) {
                ((g) bVar).a(motionEvent);
            }
            this.X1 = System.currentTimeMillis();
            u uVar = this.Y1;
            if (uVar != null) {
                SnsMethodCalculate.markStartTimeMs("onActionDown", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic$mTouchActionListener$1");
                z.a(((y) uVar).f359210a);
                SnsMethodCalculate.markEndTimeMs("onActionDown", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic$mTouchActionListener$1");
            }
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
        return zDispatchTouchEvent;
    }

    public int getTotalTouchCount() {
        SnsMethodCalculate.markStartTimeMs("getTotalTouchCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
        m2.j("AdSlideRecyclerView", "totalCount:" + this.W1, null);
        int i16 = this.W1;
        SnsMethodCalculate.markEndTimeMs("getTotalTouchCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
        return i16;
    }

    public long getTotalTouchDuration() {
        SnsMethodCalculate.markStartTimeMs("getTotalTouchDuration", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
        m2.j("AdSlideRecyclerView", "totalDuration:" + this.V1, null);
        long j16 = this.V1;
        SnsMethodCalculate.markEndTimeMs("getTotalTouchDuration", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
        return j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0224  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setTouchActionListener(u uVar) {
        SnsMethodCalculate.markStartTimeMs("setTouchActionListener", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
        this.Y1 = uVar;
        SnsMethodCalculate.markEndTimeMs("setTouchActionListener", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
    }

    public void setTouchEventProxy(b bVar) {
        SnsMethodCalculate.markStartTimeMs("setTouchEventProxy", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
        this.U1 = bVar;
        m2.j("AdSlideRecyclerView", "setTouchEventProxy:" + bVar, null);
        SnsMethodCalculate.markEndTimeMs("setTouchEventProxy", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
    }

    public AdSlideRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.U1 = null;
        this.V1 = 0L;
        this.W1 = 0;
        this.X1 = 0L;
    }
}
