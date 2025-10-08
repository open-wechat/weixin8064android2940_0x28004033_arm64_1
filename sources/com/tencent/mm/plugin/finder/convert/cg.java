package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import java.util.List;
import wq4.q04;

/* loaded from: classes2.dex */
public class cg extends ri {

    /* renamed from: q */
    public final oh5.g f97520q;

    /* JADX WARN: Illegal instructions before constructor call */
    public cg(int i16, ql2.b bVar, di5.r rVar, di5.a aVar, int i17, kotlin.jvm.internal.i iVar) {
        int i18 = (i17 & 1) != 0 ? -1 : i16;
        ql2.b itemViewConfig = (i17 & 2) != 0 ? new ql2.b() : bVar;
        di5.r rVar2 = (i17 & 4) != 0 ? null : rVar;
        di5.a aVar2 = (i17 & 8) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(itemViewConfig, "itemViewConfig");
        super(R.layout.aia, itemViewConfig, i18, rVar2, aVar2);
        this.f97520q = oh5.h.a(bg.f97445d);
    }

    @Override // c75.r
    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        FinderAuthInfo finderAuthInfo;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        q04 q04Var = (q04) ph5.n0.V(item.getFeedObject().getMediaList());
        ImageView imageView = (ImageView) holder.n(R.id.o70);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iIntValue = ((Number) ((oh5.n) this.f97520q).getValue()).intValue();
        Context context = holder.f20431e;
        int dimension = (iIntValue - ((int) context.getResources().getDimension(R.dimen.c9))) / 2;
        int iA = cl2.z.a(cl2.z.g(q04Var, true), dimension, item.getFeedObject().isLiveFeed());
        if (iA > 0) {
            layoutParams.width = dimension;
            layoutParams.height = iA;
            imageView.setLayoutParams(layoutParams);
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        oe2.l1 l1Var = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
        ql2.b bVar = this.f98756f;
        dVarE.c(l1Var, imageView, p1Var.h(bVar.f338002c ? oe2.o1.f319028g : oe2.o1.f319027f));
        ImageIndicatorView imageIndicatorView = (ImageIndicatorView) holder.n(R.id.h9l);
        if (com.tencent.mm.ui.oj.C()) {
            imageIndicatorView.f160789i = R.color.BW_100_Alpha_0_0_5;
            imageIndicatorView.f160788h = R.color.BW_100_Alpha_0_1_5;
        } else {
            imageIndicatorView.f160789i = R.color.BW_0_Alpha_0_0_5;
            imageIndicatorView.f160788h = R.color.BW_0_Alpha_0_1_5;
        }
        if (imageIndicatorView != null) {
            imageIndicatorView.setVisibility(0);
        }
        if (imageIndicatorView != null) {
            imageIndicatorView.f160785e = item.getFeedObject().getMediaList().size();
        }
        n(holder, item);
        if (o() && imageIndicatorView != null) {
            imageIndicatorView.setBackgroundColor(context.getResources().getColor(R.color.mn));
        }
        TextView textView = (TextView) holder.n(R.id.fuv);
        TextView textView2 = (TextView) holder.n(R.id.i1g);
        TextView textView3 = (TextView) holder.n(R.id.ebv);
        View viewN = holder.n(R.id.e0b);
        if (viewN != null) {
            CharSequence text = textView != null ? textView.getText() : null;
            if (text == null) {
                text = "";
            }
            viewN.setTag(R.id.e79, text);
            b32.s1 contact = item.getContact();
            viewN.setTag(R.id.e5i, Integer.valueOf((contact == null || (finderAuthInfo = contact.field_authInfo) == null) ? 0 : finderAuthInfo.getAuthIconType()));
            CharSequence text2 = textView2 != null ? textView2.getText() : null;
            if (text2 == null) {
                text2 = "0";
            }
            viewN.setTag(R.id.e61, text2);
            CharSequence text3 = textView3 != null ? textView3.getText() : null;
            if (text3 == null) {
                text3 = "";
            }
            viewN.setTag(R.id.e5o, text3);
            viewN.setTag(R.id.e73, Integer.valueOf(item.getFeedObject().getMediaType()));
        }
        if (bVar.f338002c) {
            int color = context.getResources().getColor(R.color.a0);
            int color2 = context.getResources().getColor(R.color.u7);
            View viewN2 = holder.n(R.id.fs4);
            if (viewN2 != null) {
                viewN2.setBackgroundColor(color);
            }
            View viewN3 = holder.n(R.id.lb6);
            if (viewN3 != null) {
                viewN3.setBackgroundColor(color);
            }
            View viewN4 = holder.n(R.id.l96);
            if (viewN4 != null) {
                viewN4.setBackgroundColor(color);
            }
            TextView textView4 = (TextView) holder.n(R.id.fuv);
            if (textView4 != null) {
                textView4.setTextColor(color2);
            }
            TextView textView5 = (TextView) holder.n(R.id.ebv);
            if (textView5 != null) {
                textView5.setTextColor(color2);
            }
            TextView textView6 = (TextView) holder.n(R.id.fwn);
            if (textView6 != null) {
                textView6.setTextColor(color2);
            }
            TextView textView7 = (TextView) holder.n(R.id.fvz);
            if (textView7 != null) {
                textView7.setTextColor(color2);
            }
            ImageIndicatorView imageIndicatorView2 = (ImageIndicatorView) holder.n(R.id.h9l);
            if (imageIndicatorView2 != null) {
                imageIndicatorView2.setBackgroundColor(color);
                imageIndicatorView2.f160789i = R.color.BW_100_Alpha_0_0_5;
                imageIndicatorView2.f160788h = R.color.BW_100_Alpha_0_1_5;
            }
        }
    }
}
