package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class px extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveTaskBannerView f112874d;

    /* renamed from: e */
    public final /* synthetic */ Context f112875e;

    public px(FinderLiveTaskBannerView finderLiveTaskBannerView, Context context) {
        this.f112874d = finderLiveTaskBannerView;
        this.f112875e = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        LinkedList linkedList = this.f112874d.f111167g;
        if (linkedList != null) {
            return linkedList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        kx holder = (kx) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderLiveTaskBannerView finderLiveTaskBannerView = this.f112874d;
        LinkedList linkedList = finderLiveTaskBannerView.f111167g;
        jx jxVar = linkedList != null ? (jx) linkedList.get(i16) : null;
        Context context = this.f112875e;
        if (jxVar != null) {
            MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) holder.itemView.findViewById(R.id.fn3);
            mMRoundCornerImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.e().c(new oe2.z3(jxVar.a(), com.tencent.mm.plugin.finder.storage.f40.f119621e), mMRoundCornerImageView, p1Var.h(oe2.o1.f319025d));
            mMRoundCornerImageView.setTag(R.id.e72, jxVar.b());
            mMRoundCornerImageView.setRadius(is4.a.b(context, 8));
            mMRoundCornerImageView.setId(R.id.fn5);
            ((NeatTextView) holder.itemView.findViewById(R.id.fn4)).b(jxVar.b());
        }
        holder.itemView.setTag(Integer.valueOf(i16));
        holder.itemView.setOnClickListener(new ox(finderLiveTaskBannerView, context, this));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        FinderLiveTaskBannerView finderLiveTaskBannerView = this.f112874d;
        View viewInflate = LayoutInflater.from(finderLiveTaskBannerView.getMContext()).inflate(R.layout.b05, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new kx(finderLiveTaskBannerView, viewInflate);
    }
}
