package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import wq4.bm2;

/* loaded from: classes2.dex */
public final class e2 extends com.tencent.mm.plugin.finder.convert.b {

    /* renamed from: g, reason: collision with root package name */
    public final Context f121404g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f121405h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(c75.s0 holder, BaseFinderFeed currentItem) {
        super(holder, currentItem);
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(currentItem, "currentItem");
        this.f121404g = holder.itemView.getContext();
        this.f121405h = (TextView) holder.n(R.id.tr6);
    }

    @Override // com.tencent.mm.plugin.finder.convert.b, com.tencent.mm.plugin.finder.convert.o0
    public void b() throws Resources.NotFoundException {
        String string;
        oh5.l lVar;
        lq1.v vVar;
        this.f97407f.alive();
        jm2.m1 m1Var = jm2.m1.f281151h;
        BaseFinderFeed baseFinderFeed = this.f97406e;
        int iG = m1Var.g(baseFinderFeed.getFeedObject().getFeedObject());
        Context context = this.f121404g;
        if (iG != 0) {
            lVar = new oh5.l(Boolean.FALSE, null);
        } else {
            kotlin.jvm.internal.o.f(context, "context");
            if (baseFinderFeed.j(context)) {
                string = baseFinderFeed.B(context);
            } else {
                bm2 flow_card_recommand_reason = baseFinderFeed.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
                string = flow_card_recommand_reason != null ? flow_card_recommand_reason.getString(0) : null;
            }
            lVar = new oh5.l(Boolean.valueOf(((string == null || string.length() == 0) || baseFinderFeed.getFeedObject().isMemberFeed()) ? false : true), string);
        }
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        String str = (String) lVar.f319908e;
        if (!zBooleanValue) {
            c(false);
            return;
        }
        c(true);
        TextView textView = this.f121405h;
        if (textView != null) {
            SpannableString spannableStringYa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).ya(textView.getContext(), str, (int) textView.getTextSize(), 1);
            bv4.m mVarC = bv4.n0.c(pp2.w5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            kotlin.jvm.internal.o.d(spannableStringYa);
            textView.setText(pp2.w5.u5((pp2.w5) mVarC, spannableStringYa, (int) textView.getTextSize(), true, null, 0, null, 56, null));
            textView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
        }
        kotlin.jvm.internal.o.f(context, "context");
        if (!baseFinderFeed.j(context) || (vVar = (lq1.v) bv4.n0.c(lq1.v.class)) == null || textView == null) {
            return;
        }
        kq1.a aVar = (kq1.a) vVar;
        aVar.pe(textView, "from_finderuin_sns");
        aVar.ae(textView, 32, 25496);
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        Context context2 = textView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        pp2.k9 k9VarWc = ((dz0.d2) paVar).Wc(context2);
        aVar.da(textView, new d2(k9VarWc != null ? ((jz) k9VarWc).J3() : null));
    }

    public final void c(boolean z16) {
        TextView textView = this.f121405h;
        if (textView == null) {
            return;
        }
        textView.setVisibility(z16 ? 0 : 4);
    }
}
