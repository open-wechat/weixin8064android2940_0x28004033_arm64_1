package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.m10;
import java.util.List;

/* loaded from: classes2.dex */
public final class as extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final String f97396e;

    public as(String reportSessionId) {
        kotlin.jvm.internal.o.g(reportSessionId, "reportSessionId");
        this.f97396e = reportSessionId;
    }

    @Override // c75.r
    public View c(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int i16 = jp2.y.f281769m;
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jp2.y yVar = new jp2.y(context, jp2.u.f281763d, null);
        float fB = is4.a.b(context, 8);
        yVar.setCornerRadius(new m10(fB, fB, fB, fB));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(is4.a.d(context, com.tencent.mm.ui.oj.C() ? R.color.BW_100_Alpha_0_0_8 : R.color.f35393an));
        m10 cornerRadius = yVar.getCornerRadius();
        if (cornerRadius != null) {
            float f16 = cornerRadius.f101480a;
            float f17 = cornerRadius.f101481b;
            float f18 = cornerRadius.f101483d;
            float f19 = cornerRadius.f101482c;
            gradientDrawable.setCornerRadii(new float[]{f16, f16, f17, f17, f18, f18, f19, f19});
        }
        yVar.setBackground(gradientDrawable);
        return yVar;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.n1 item = (sf2.n1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        View itemView = holder.itemView;
        if (itemView instanceof jp2.y) {
            kotlin.jvm.internal.o.f(itemView, "itemView");
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(itemView, "product_tab_product_card");
            aVar.da(itemView, new zr(itemView, this, i16, item));
            aVar.xd(itemView, 40, 12, false);
            Context context = holder.f20431e;
            int iB = is4.a.B(context) - (is4.a.a(context, 24.0f) / 2);
            View view = holder.itemView;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.widget.product.ProductCardView");
            ((jp2.y) view).d(item.f355481d, iB);
        }
    }
}
