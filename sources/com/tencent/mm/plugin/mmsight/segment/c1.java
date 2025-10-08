package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Bitmap;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SegmentClipRecyclerThumbBarView f140194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f140195e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f140196f;

    public c1(SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView, long j16, Bitmap bitmap) {
        this.f140194d = segmentClipRecyclerThumbBarView;
        this.f140195e = j16;
        this.f140196f = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        int iIndexOf;
        SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView = this.f140194d;
        Iterator it = segmentClipRecyclerThumbBarView.f140123y.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            p0 p0Var = (p0) next;
            if ((p0Var instanceof u0) && ((u0) p0Var).f140288b == this.f140195e) {
                break;
            }
        }
        p0 p0Var2 = (p0) next;
        if (p0Var2 == null || (iIndexOf = segmentClipRecyclerThumbBarView.f140123y.indexOf(p0Var2)) < 0) {
            return;
        }
        p0Var2.f140268a = this.f140196f;
        segmentClipRecyclerThumbBarView.B.notifyItemChanged(iIndexOf);
    }
}
