package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SegmentClipRecyclerThumbBarView f140299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f140300e;

    public x0(SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView, Bitmap bitmap) {
        this.f140299d = segmentClipRecyclerThumbBarView;
        this.f140300e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t0 t0Var = this.f140299d.B;
        t0Var.f140285e = this.f140300e;
        t0Var.notifyDataSetChanged();
    }
}
