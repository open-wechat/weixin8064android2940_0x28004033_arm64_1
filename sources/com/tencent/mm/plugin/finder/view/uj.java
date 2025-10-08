package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import wq4.q04;

/* loaded from: classes2.dex */
public final class uj extends uw4.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wj f125136g;

    public uj(wj wjVar) {
        this.f125136g = wjVar;
    }

    @Override // uw4.d, androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        uw4.e holder = (uw4.e) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onBindViewHolder(holder, i16);
        q04 q04Var = (q04) v(i16);
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.lih);
        ImageView imageView2 = (ImageView) holder.itemView.findViewById(R.id.agk);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(holder.f20431e.getResources().getDisplayMetrics().widthPixels, -2);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        wj wjVar = this.f125136g;
        imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, wjVar.f125268p.getHeight() < 0 ? -1 : wjVar.f125268p.getHeight()));
        imageView.post(new sj(q04Var, imageView));
        imageView2.post(new tj(q04Var, imageView2));
    }

    @Override // uw4.d
    public View y(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = com.tencent.mm.ui.ad.b(parent.getContext()).inflate(R.layout.b_4, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
