package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Bitmap;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SegmentClipRecyclerThumbBarView f140204d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView) {
        super(2);
        this.f140204d = segmentClipRecyclerThumbBarView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView = this.f140204d;
        RecyclerView recyclerView = segmentClipRecyclerThumbBarView.f140114p;
        if (recyclerView != null) {
            recyclerView.post(new c1(segmentClipRecyclerThumbBarView, jLongValue, bitmap));
        }
        return oh5.f0.f319900a;
    }
}
