package com.tencent.mm.plugin.finder.drama.detail;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.List;
import wq4.rb2;
import wq4.xe2;

/* loaded from: classes2.dex */
public final class a extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderNativeDramaDetailEpisodeUIC f99455e;

    public a(FinderNativeDramaDetailEpisodeUIC finderNativeDramaDetailEpisodeUIC) {
        this.f99455e = finderNativeDramaDetailEpisodeUIC;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e2u;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        c42.b item = (c42.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.n(R.id.stt);
        rb2 rb2Var = item.f19515d;
        xe2 xe2Var = (xe2) rb2Var.getCustom(1);
        Integer numValueOf = xe2Var != null ? Integer.valueOf(xe2Var.getInteger(2)) : null;
        if (textView != null) {
            xe2 xe2Var2 = (xe2) rb2Var.getCustom(1);
            textView.setText(xe2Var2 != null ? Integer.valueOf(xe2Var2.getInteger(2)).toString() : null);
        }
        FinderNativeDramaDetailEpisodeUIC finderNativeDramaDetailEpisodeUIC = this.f99455e;
        boolean z17 = numValueOf != null && numValueOf.intValue() == finderNativeDramaDetailEpisodeUIC.f99442f;
        ImageView imageView = (ImageView) holder.n(R.id.sts);
        oj.p0(textView.getPaint());
        xe2 xe2Var3 = (xe2) rb2Var.getCustom(1);
        boolean z18 = xe2Var3 != null && xe2Var3.getInteger(3) == 1;
        Context context = holder.f20431e;
        if (!z18) {
            xe2 xe2Var4 = (xe2) rb2Var.getCustom(1);
            if (!(xe2Var4 != null && xe2Var4.getInteger(1) == 1) && finderNativeDramaDetailEpisodeUIC.f99444h != 1) {
                imageView.setVisibility(0);
                imageView.setImageResource(R.raw.finder_icons_filled_lock);
                if (z17) {
                    textView.setBackgroundResource(R.drawable.d4r);
                    textView.setTextColor(context.getResources().getColor(R.color.aaz));
                    return;
                } else {
                    textView.setBackgroundResource(R.drawable.d1y);
                    textView.setTextColor(context.getResources().getColor(R.color.q_));
                    return;
                }
            }
        }
        imageView.setVisibility(8);
        if (z17) {
            textView.setBackgroundResource(R.drawable.d1x);
            textView.setTextColor(context.getResources().getColor(R.color.f35384ae));
        } else {
            textView.setBackgroundResource(R.drawable.f38639cp3);
            textView.setTextColor(context.getResources().getColor(R.color.abw));
        }
    }
}
