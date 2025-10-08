package com.tencent.mm.plugin.finder.gallery;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.cg;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import java.util.List;

/* loaded from: classes2.dex */
public final class k extends cg {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ m f105554r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar) {
        super(0, null, null, null, 15, null);
        this.f105554r = mVar;
    }

    @Override // com.tencent.mm.plugin.finder.convert.cg, c75.r
    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        m mVar = this.f105554r;
        if (mVar.d()) {
            Context context = holder.f20431e;
            int color = context.getResources().getColor(R.color.f35355w);
            int color2 = context.getResources().getColor(R.color.BW_100_Alpha_0_8);
            int color3 = context.getResources().getColor(R.color.f35393an);
            View viewN = holder.n(R.id.f41390fs4);
            if (viewN != null) {
                viewN.setBackgroundColor(color);
            }
            TextView textView = (TextView) holder.n(R.id.fuv);
            if (textView != null) {
                textView.setTextColor(color2);
            }
            TextView textView2 = (TextView) holder.n(R.id.ebv);
            if (textView2 != null) {
                textView2.setTextColor(color3);
            }
            ImageIndicatorView imageIndicatorView = (ImageIndicatorView) holder.n(R.id.h9l);
            if (imageIndicatorView != null) {
                imageIndicatorView.setBackgroundColor(context.getResources().getColor(R.color.f35355w));
            }
        }
        ImageView imageView = (ImageView) holder.n(R.id.e_e);
        TextView textView3 = (TextView) holder.n(R.id.fuv);
        imageView.setClickable(false);
        imageView.setEnabled(false);
        textView3.setClickable(false);
        textView3.setEnabled(false);
        p52.d dVar = p52.d.f324422a;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        dVar.a(itemView, item, true, mVar.d());
    }
}
