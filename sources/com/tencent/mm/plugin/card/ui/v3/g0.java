package com.tencent.mm.plugin.card.ui.v3;

import android.graphics.Color;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.widget.CardTagTextView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ar;
import wq4.er;

/* loaded from: classes4.dex */
public final class g0 extends c75.r {

    /* renamed from: e */
    public final /* synthetic */ CouponCardListUI f89941e;

    public g0(CouponCardListUI couponCardListUI) {
        this.f89941e = couponCardListUI;
    }

    @Override // c75.r
    public int e() {
        return R.layout.q1;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws NoSuchAlgorithmException {
        int i18;
        boolean z17;
        w item = (w) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        er erVarA = item.a();
        String str = erVarA.f398415e;
        if (str == null || str.length() == 0) {
            ((ImageView) holder.n(R.id.bvk)).setImageResource(R.raw.card_default_merchant_icon);
        } else {
            View viewN = holder.n(R.id.bvk);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            String card_element_mch_icon = erVarA.f398415e;
            kotlin.jvm.internal.o.f(card_element_mch_icon, "card_element_mch_icon");
            um1.b0.c((ImageView) viewN, card_element_mch_icon, 0.0f, true, R.raw.card_default_merchant_icon, 0, 0, 100, null);
        }
        ImageView imageView = (ImageView) holder.n(R.id.bvk);
        CouponCardListUI couponCardListUI = this.f89941e;
        b0 b0Var = new b0(couponCardListUI, holder);
        imageView.setOnClickListener(b0Var);
        TextView textView = (TextView) holder.n(R.id.bvo);
        String str2 = erVarA.f398416f;
        if (str2 == null || str2.length() == 0) {
            textView.setText("");
        } else {
            v vVar = new v(couponCardListUI, couponCardListUI.getContext().getResources().getColor(R.color.a0c), couponCardListUI.getContext().getResources().getColor(R.color.a61), new c0(b0Var));
            SpannableString spannableString = new SpannableString(erVarA.f398416f);
            spannableString.setSpan(vVar, 0, spannableString.length(), 18);
            textView.setClickable(true);
            textView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(couponCardListUI.getContext()));
            textView.setText(spannableString);
        }
        boolean z18 = !item.f90012f ? erVarA.f398428u == 1 : item.f90011e;
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.bvd);
        ViewGroup viewGroup2 = (ViewGroup) holder.n(R.id.bvg);
        viewGroup.removeAllViews();
        LinkedList card_element_coupon_list = erVarA.f398423p;
        int i19 = 8;
        if (z18) {
            kotlin.jvm.internal.o.f(card_element_coupon_list, "card_element_coupon_list");
            if (!card_element_coupon_list.isEmpty()) {
                o(-1, card_element_coupon_list.size(), holder, item, i16);
                viewGroup.setVisibility(0);
                item.f90011e = true;
                i19 = 8;
            } else {
                viewGroup.setVisibility(8);
            }
            String str3 = erVarA.f398424q;
            if (!(str3 == null || str3.length() == 0)) {
                r(holder, item, i16);
                viewGroup2.setVisibility(0);
            } else if (erVarA.f398430w < card_element_coupon_list.size()) {
                p(holder, item, i16);
            } else {
                viewGroup2.setVisibility(i19);
            }
            z17 = true;
        } else {
            kotlin.jvm.internal.o.f(card_element_coupon_list, "card_element_coupon_list");
            if (!card_element_coupon_list.isEmpty()) {
                i18 = 8;
                o(-1, erVarA.f398430w, holder, item, i16);
                viewGroup.setVisibility(0);
                item.f90011e = false;
            } else {
                i18 = 8;
                viewGroup.setVisibility(8);
            }
            if (erVarA.f398430w >= card_element_coupon_list.size()) {
                String str4 = erVarA.f398424q;
                if (str4 == null || str4.length() == 0) {
                    viewGroup2.setVisibility(i18);
                } else {
                    r(holder, item, i16);
                    viewGroup2.setVisibility(0);
                }
            } else {
                q(holder, item, i16);
                viewGroup2.setVisibility(0);
            }
            z17 = true;
        }
        item.f90012f = z17;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void n(View view, ViewGroup viewGroup) {
        if (viewGroup.getChildCount() == 0) {
            viewGroup.addView(view);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, is4.a.b(viewGroup.getContext(), 84));
        marginLayoutParams.topMargin = is4.a.b(viewGroup.getContext(), 8);
        viewGroup.addView(view, new LinearLayout.LayoutParams(marginLayoutParams));
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x022d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0238 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r20, int r21, c75.s0 r22, com.tencent.mm.plugin.card.ui.v3.w r23, int r24) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.card.ui.v3.g0.o(int, int, c75.s0, com.tencent.mm.plugin.card.ui.v3.w, int):void");
    }

    public final void p(c75.s0 s0Var, w wVar, int i16) {
        wVar.a();
        TextView textView = (TextView) s0Var.n(R.id.bvh);
        ImageView imageView = (ImageView) s0Var.n(R.id.bvf);
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.bvg);
        textView.setText(a3.f181964e.getString(R.string.asq));
        viewGroup.setOnClickListener(new d0(this, s0Var, wVar, i16));
        imageView.setImageResource(R.drawable.bz1);
        imageView.setVisibility(0);
    }

    public final void q(c75.s0 s0Var, w wVar, int i16) {
        er erVarA = wVar.a();
        TextView textView = (TextView) s0Var.n(R.id.bvh);
        ImageView imageView = (ImageView) s0Var.n(R.id.bvf);
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.bvg);
        textView.setText(a3.f181964e.getString(R.string.ass, Integer.valueOf(erVarA.f398429v - erVarA.f398430w)));
        viewGroup.setOnClickListener(new e0(this.f89941e, this, s0Var, wVar, i16));
        imageView.setImageResource(R.drawable.bz0);
        imageView.setVisibility(0);
    }

    public final void r(c75.s0 s0Var, w wVar, int i16) {
        er erVarA = wVar.a();
        TextView textView = (TextView) s0Var.n(R.id.bvh);
        ImageView imageView = (ImageView) s0Var.n(R.id.bvf);
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.bvg);
        if (x8.K0(erVarA.f398424q)) {
            return;
        }
        if (!x8.K0(erVarA.f398425r)) {
            textView.setTextColor(Color.parseColor(erVarA.f398425r));
        }
        textView.setText(erVarA.f398424q);
        imageView.setImageResource(R.drawable.byh);
        viewGroup.setOnClickListener(new f0(erVarA));
    }

    public final void s(List list, LinearLayout linearLayout) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ar arVar = (ar) it.next();
            CouponCardListUI couponCardListUI = this.f89941e;
            CardTagTextView cardTagTextView = new CardTagTextView(couponCardListUI.getContext());
            AppCompatActivity context = couponCardListUI.getContext();
            cardTagTextView.setMinHeight(is4.a.b(context, 18));
            cardTagTextView.setMinWidth(is4.a.b(context, 56));
            int iB = is4.a.b(context, 8);
            int iB2 = is4.a.b(context, 4);
            cardTagTextView.setPadding(iB, iB2, iB, iB2);
            cardTagTextView.setText(arVar.f395021d);
            cardTagTextView.setTextSize(1, 10.0f);
            if (x8.K0(arVar.f395022e)) {
                cardTagTextView.setTextColor(-1);
            } else {
                cardTagTextView.setTextColor(Color.parseColor(arVar.f395022e));
            }
            if (x8.K0(arVar.f395023f)) {
                cardTagTextView.setFillColor(um1.a0.a(-16777216, 26));
            } else {
                cardTagTextView.setFillColor(um1.a0.b(arVar.f395023f, arVar.f395026i));
            }
            linearLayout.addView(cardTagTextView);
        }
    }
}
