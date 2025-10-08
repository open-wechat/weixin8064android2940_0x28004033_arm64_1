package com.tencent.mm.plugin.finder.view.notice;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.a;
import com.tencent.mm.plugin.finder.assist.s7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import j42.n;
import ko2.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.l1;
import wq4.ym2;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/notice/NoticeCouponMiniInfoView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class NoticeCouponMiniInfoView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f124692d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f124693e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeCouponMiniInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewInflate = View.inflate(context, R.layout.f45025aw3, this);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        View viewFindViewById = viewGroup.findViewById(R.id.ewc);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f124692d = textView;
        View viewFindViewById2 = viewGroup.findViewById(R.id.f41169ew4);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f124693e = (TextView) viewFindViewById2;
        n.b(textView, true);
        oj.q0(textView.getPaint());
    }

    public static void a(NoticeCouponMiniInfoView noticeCouponMiniInfoView, boolean z16, ym2 ym2Var, boolean z17, boolean z18, boolean z19, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        if ((i16 & 8) != 0) {
            z18 = false;
        }
        if ((i16 & 16) != 0) {
            z19 = false;
        }
        noticeCouponMiniInfoView.setOnClickListener(null);
        if (ym2Var == null) {
            m2.j("Finder.NoticeCouponMiniInfoView", "#renderCouponView couponInfo is null", null);
            noticeCouponMiniInfoView.setVisibility(8);
            return;
        }
        if (!s7.a(ym2Var)) {
            m2.j("Finder.NoticeCouponMiniInfoView", "#renderCouponView isCanBeShow = false", null);
            noticeCouponMiniInfoView.setVisibility(8);
            return;
        }
        StringBuilder sb6 = new StringBuilder("#renderCouponView couponId=");
        sb6.append(ym2Var.getString(0));
        sb6.append(" stockId=");
        sb6.append(ym2Var.getString(1));
        sb6.append(" current_count=");
        l1 l1Var = (l1) ym2Var.getCustom(19);
        sb6.append(l1Var != null ? Integer.valueOf(l1Var.getInteger(0)) : null);
        m2.j("Finder.NoticeCouponMiniInfoView", sb6.toString(), null);
        TextView textView = noticeCouponMiniInfoView.f124693e;
        if (z18) {
            textView.setTextColor(noticeCouponMiniInfoView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
        } else if (z19) {
            textView.setTextColor(noticeCouponMiniInfoView.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        } else {
            textView.setTextColor(noticeCouponMiniInfoView.getContext().getResources().getColor(R.color.FG_0));
        }
        noticeCouponMiniInfoView.setVisibility(0);
        noticeCouponMiniInfoView.f124692d.setText(ym2Var.getString(20));
        if (!z17) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        l1 l1Var2 = (l1) ym2Var.getCustom(19);
        if (l1Var2 != null && a.a(l1Var2)) {
            textView.setText(noticeCouponMiniInfoView.getContext().getResources().getString(R.string.cse));
        } else if (z16) {
            textView.setText(noticeCouponMiniInfoView.getContext().getResources().getString(R.string.csa));
        } else {
            textView.setText(noticeCouponMiniInfoView.getContext().getResources().getString(R.string.lhv));
        }
        textView.post(new f0(noticeCouponMiniInfoView));
    }
}
