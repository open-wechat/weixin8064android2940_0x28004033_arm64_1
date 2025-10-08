package com.tencent.mm.plugin.card.ui.v3;

import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.widget.CardTagTextView;
import com.tencent.mm.plugin.card.widget.MemberCardTopCropImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;
import java.util.List;
import wq4.ar;

/* loaded from: classes4.dex */
public final class c1 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89920e;

    public c1(VipCardListUI vipCardListUI) {
        this.f89920e = vipCardListUI;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44427q8;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException, NoSuchAlgorithmException {
        t0 item = (t0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.bwc);
        textView.setText(item.a().f395852e);
        oj.o0(textView.getPaint(), 0.8f);
        holder.q(R.id.bw5, item.a().f395853f);
        ImageView imageView = (ImageView) holder.n(R.id.bw7);
        String str = item.a().f395865u;
        VipCardListUI vipCardListUI = this.f89920e;
        if (str != null) {
            int dimensionPixelSize = vipCardListUI.getResources().getDimensionPixelSize(R.dimen.f36535df);
            kotlin.jvm.internal.o.d(imageView);
            String card_icon_url = item.a().f395865u;
            kotlin.jvm.internal.o.f(card_icon_url, "card_icon_url");
            um1.b0.c(imageView, card_icon_url, 0.0f, false, R.raw.card_default_merchant_icon, dimensionPixelSize, dimensionPixelSize, 12, null);
        }
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.bw9);
        if (linearLayout.getChildCount() > 0) {
            linearLayout.removeAllViews();
        }
        if (item.a().f395857m.isEmpty()) {
            linearLayout.setVisibility(8);
        } else {
            LinkedList<ar> coupon_label = item.a().f395857m;
            kotlin.jvm.internal.o.f(coupon_label, "coupon_label");
            for (ar arVar : coupon_label) {
                CardTagTextView cardTagTextView = new CardTagTextView(vipCardListUI.getContext());
                AppCompatActivity context = vipCardListUI.getContext();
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
            linearLayout.setVisibility(0);
        }
        View viewN = holder.n(R.id.f40403bw3);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        MemberCardTopCropImageView memberCardTopCropImageView = (MemberCardTopCropImageView) viewN;
        Object tag = memberCardTopCropImageView.getTag();
        String str2 = item.a().f395851d;
        if (str2 == null) {
            str2 = "";
        }
        if ((tag instanceof String) && !TextUtils.isEmpty((CharSequence) tag) && tag.equals(str2)) {
            return;
        }
        memberCardTopCropImageView.setTag(str2);
        v0 v0Var = new v0(vipCardListUI, memberCardTopCropImageView, item);
        if (vipCardListUI.P <= 0 || vipCardListUI.Q <= 0) {
            vipCardListUI.P = holder.itemView.getHeight();
            int width = holder.itemView.getWidth();
            vipCardListUI.Q = width;
            if (vipCardListUI.P <= 0 || width <= 0) {
                holder.itemView.post(new u0(vipCardListUI, holder, v0Var));
                return;
            }
        }
        v0Var.invoke();
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) holder.n(R.id.bw7);
        VipCardListUI vipCardListUI = this.f89920e;
        roundCornerImageView.r(is4.a.b(vipCardListUI.getContext(), 1), vipCardListUI.getResources().getColor(R.color.f35393an));
        holder.itemView.setOnClickListener(new w0(holder, vipCardListUI));
        holder.itemView.setOnLongClickListener(new z0(holder, vipCardListUI, this));
    }
}
