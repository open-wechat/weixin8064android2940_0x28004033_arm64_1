package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes10.dex */
public final class t0 extends c2 {

    /* renamed from: d */
    public final q0 f140284d;

    /* renamed from: e */
    public Bitmap f140285e;

    /* renamed from: f */
    public final /* synthetic */ SegmentClipRecyclerThumbBarView f140286f;

    public t0(SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView, q0 q0Var) {
        this.f140286f = segmentClipRecyclerThumbBarView;
        this.f140284d = q0Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f140286f.f140123y.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        r0 holder = (r0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView = this.f140286f;
        p0 p0Var = (p0) segmentClipRecyclerThumbBarView.f140123y.get(i16);
        boolean z16 = p0Var instanceof u0;
        ImageView imageView = holder.f140281d;
        if (!z16) {
            if (p0Var instanceof s0) {
                imageView.setImageBitmap(p0Var.f140268a);
                return;
            }
            return;
        }
        if (p0Var.f140268a != null) {
            if (!r1.isRecycled()) {
                imageView.setImageBitmap(p0Var.f140268a);
                return;
            }
            return;
        }
        if (this.f140285e != null && (!r1.isRecycled())) {
            imageView.setImageBitmap(this.f140285e);
        }
        HashSet hashSet = segmentClipRecyclerThumbBarView.f140124z;
        long j16 = ((u0) p0Var).f140288b;
        if (hashSet.contains(Long.valueOf(j16))) {
            return;
        }
        q0 q0Var = this.f140284d;
        if (q0Var != null) {
            List listC = ph5.b0.c(Long.valueOf(j16));
            listC.toString();
            SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView2 = ((e1) q0Var).f140208a;
            d1 d1Var = new d1(segmentClipRecyclerThumbBarView2);
            l65.k kVar = segmentClipRecyclerThumbBarView2.f140122x;
            if (kVar != null) {
                ((l65.h) kVar).a(listC, d1Var);
            }
        }
        hashSet.add(Long.valueOf(j16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        ImageView imageView = new ImageView(parent.getContext());
        SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView = this.f140286f;
        imageView.setLayoutParams(new ViewGroup.LayoutParams(segmentClipRecyclerThumbBarView.f140111m, segmentClipRecyclerThumbBarView.f140110i));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new r0(imageView);
    }
}
