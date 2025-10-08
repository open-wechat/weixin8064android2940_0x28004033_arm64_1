package com.tencent.mm.plugin.card.ui.v3;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.widget.MemberCardTopCropImageView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* loaded from: classes4.dex */
public final class j extends c75.r {

    /* renamed from: e */
    public final /* synthetic */ CardHomePageV3UI f89954e;

    public j(CardHomePageV3UI cardHomePageV3UI) {
        this.f89954e = cardHomePageV3UI;
    }

    @Override // c75.r
    public int e() {
        return R.layout.q5;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException, NoSuchAlgorithmException {
        a item = (a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.q(R.id.bvx, item.a().f400196g);
        oj.o0(((TextView) holder.n(R.id.bvx)).getPaint(), 0.8f);
        holder.q(R.id.bvr, item.a().f400195f);
        Object tag = holder.itemView.getTag();
        String str = item.a().f400194e;
        if (str == null) {
            str = "";
        }
        if ((tag instanceof String) && !TextUtils.isEmpty((CharSequence) tag) && tag.equals(str)) {
            return;
        }
        holder.itemView.setTag(str);
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) holder.n(R.id.bvs);
        CardHomePageV3UI cardHomePageV3UI = this.f89954e;
        roundCornerImageView.r(is4.a.b(cardHomePageV3UI.getContext(), 1), cardHomePageV3UI.getResources().getColor(R.color.an));
        roundCornerImageView.setImageDrawable(null);
        String str2 = item.a().f400200n;
        if (str2 != null) {
            int dimensionPixelSize = cardHomePageV3UI.getResources().getDimensionPixelSize(R.dimen.df);
            um1.b0.b(roundCornerImageView, str2, 0.0f, true, R.raw.card_default_merchant_icon, dimensionPixelSize, dimensionPixelSize);
        }
        if (item.a().f400199m == 3) {
            holder.r(R.id.bvx, cardHomePageV3UI.getResources().getColor(R.color.f_));
            holder.r(R.id.bvr, cardHomePageV3UI.getResources().getColor(R.color.f_));
            View viewN = holder.n(R.id.bvx);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            ((TextView) viewN).setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            View viewN2 = holder.n(R.id.bvr);
            kotlin.jvm.internal.o.f(viewN2, "getView(...)");
            ((TextView) viewN2).setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            holder.s(R.id.bvq, 8);
            holder.s(R.id.bvu, 0);
            holder.s(R.id.bvp, 8);
            return;
        }
        holder.r(R.id.bvx, cardHomePageV3UI.getResources().getColor(R.color.an));
        holder.r(R.id.bvr, cardHomePageV3UI.getResources().getColor(R.color.BW_100_Alpha_0_8));
        View viewN3 = holder.n(R.id.bvx);
        kotlin.jvm.internal.o.f(viewN3, "getView(...)");
        ((TextView) viewN3).setShadowLayer(is4.a.b(r13.getContext(), 4), 0.0f, 0.0f, cardHomePageV3UI.getResources().getColor(R.color.UN_BW_0_Alpha_0_2));
        View viewN4 = holder.n(R.id.bvr);
        kotlin.jvm.internal.o.f(viewN4, "getView(...)");
        ((TextView) viewN4).setShadowLayer(is4.a.b(r13.getContext(), 4), 0.0f, 0.0f, cardHomePageV3UI.getResources().getColor(R.color.UN_BW_0_Alpha_0_2));
        holder.s(R.id.bvu, 8);
        View viewN5 = holder.n(R.id.bvq);
        kotlin.jvm.internal.o.f(viewN5, "getView(...)");
        MemberCardTopCropImageView memberCardTopCropImageView = (MemberCardTopCropImageView) viewN5;
        memberCardTopCropImageView.setImageDrawable(null);
        c cVar2 = new c(cardHomePageV3UI, holder, memberCardTopCropImageView, item);
        if (cardHomePageV3UI.f89871x <= 0 || cardHomePageV3UI.f89872y <= 0) {
            cardHomePageV3UI.f89871x = holder.itemView.getHeight();
            int width = holder.itemView.getWidth();
            cardHomePageV3UI.f89872y = width;
            if (cardHomePageV3UI.f89871x <= 0 || width <= 0) {
                holder.itemView.post(new b(cardHomePageV3UI, holder, cVar2));
                return;
            }
        }
        cVar2.invoke();
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.bvw);
        CardHomePageV3UI cardHomePageV3UI = this.f89954e;
        viewGroup.setOnClickListener(new d(holder, cardHomePageV3UI));
        viewGroup.setOnLongClickListener(new g(holder, cardHomePageV3UI, this));
    }
}
