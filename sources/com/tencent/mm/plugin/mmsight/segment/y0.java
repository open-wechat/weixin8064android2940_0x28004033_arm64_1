package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Bitmap;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SegmentClipRecyclerThumbBarView f140307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView) {
        super(2);
        this.f140307d = segmentClipRecyclerThumbBarView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView = this.f140307d;
        RecyclerView recyclerView = segmentClipRecyclerThumbBarView.f140114p;
        if (recyclerView != null) {
            recyclerView.post(new x0(segmentClipRecyclerThumbBarView, bitmap));
        }
        return oh5.f0.f319900a;
    }
}
