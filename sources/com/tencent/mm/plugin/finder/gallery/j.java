package com.tencent.mm.plugin.finder.gallery;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spanned;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.mj;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.search.k4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes2.dex */
public final class j extends mj {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ m f105551r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar) {
        super(0, null, null, null, 15, null);
        this.f105551r = mVar;
    }

    @Override // com.tencent.mm.plugin.finder.convert.mj, c75.r
    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        m mVar = this.f105551r;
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
        }
        TextView textView3 = (TextView) holder.n(R.id.ebv);
        if (textView3 != null) {
            if (x8.K0(item.getFeedObject().getDescription())) {
                textView3.setVisibility(8);
                textView3.setText("");
            } else {
                textView3.setVisibility(0);
                k4 k4Var = k4.f118307a;
                int i18 = k4.f118308b;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context2 = a3.f181960a;
                String description = item.getFeedObject().getDescription();
                TextPaint paint = textView3.getPaint();
                kotlin.jvm.internal.o.f(paint, "getPaint(...)");
                Spanned spannedB = k4Var.b(description, paint, i18, "", true);
                ((w90.e) xVar).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.n(context2, spannedB, 0.0f));
            }
        }
        ImageView imageView = (ImageView) holder.n(R.id.e_e);
        TextView textView4 = (TextView) holder.n(R.id.fuv);
        imageView.setClickable(false);
        imageView.setEnabled(false);
        textView4.setClickable(false);
        textView4.setEnabled(false);
        p52.d dVar = p52.d.f324422a;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        dVar.a(itemView, item, true, mVar.d());
    }
}
