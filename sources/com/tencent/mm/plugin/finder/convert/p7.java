package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;
import com.tencent.mm.plugin.finder.view.FinderInteractionLabelGroupView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ix0;
import wq4.l61;
import wq4.p61;

/* loaded from: classes2.dex */
public final class p7 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b8q;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.b1 item = (sf2.b1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (!(list == null || list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b(it.next(), 1)) {
                    n(item, holder, i16);
                }
            }
            return;
        }
        if (item.f355270f != null) {
            View viewN = holder.n(R.id.i1t);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN2 = holder.n(R.id.t4g);
            if (viewN2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                FinderMsgContract.p(FinderMsgContract.f115902a, viewN2, item.f355270f, "like_panel_red_envelope_banner", item.f355269e, 2, null, 32, null);
            }
            View viewN3 = holder.n(R.id.t4d);
            if (viewN3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN4 = holder.n(R.id.t4e);
            if (viewN4 == null) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN5 = holder.n(R.id.i1t);
        if (viewN5 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN6 = holder.n(R.id.t4g);
        if (viewN6 != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewN6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = (TextView) holder.n(R.id.f41038ed5);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.pa paVar = (dz0.pa) mVarC;
        ix0 ix0Var = item.f355268d;
        String strQ4 = dz0.pa.q4(paVar, ix0Var.f401937g, ix0Var.f401934d, false, 4, null);
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(holder.f20431e, strQ4));
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        FlexboxLayout.LayoutParams layoutParams2 = layoutParams instanceof FlexboxLayout.LayoutParams ? (FlexboxLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.f25823i = (int) textView.getPaint().measureText(j42.q0.e(textView.getText().toString(), 4));
        }
        ImageView imageView = (ImageView) holder.n(R.id.f41037ed4);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarL = p1Var.l();
        oe2.w wVar = new oe2.w(ix0Var.f401935e, null, 2, null);
        kotlin.jvm.internal.o.d(imageView);
        dVarL.c(wVar, imageView, p1Var.h(oe2.o1.f319033o));
        WeImageView weImageView = (WeImageView) holder.n(R.id.frp);
        if (weImageView != null) {
            l61 l61Var = ix0Var.f401948u;
            int i18 = l61Var != null && l61Var.getInteger(0) == 1 ? 0 : 8;
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(Integer.valueOf(i18));
            Collections.reverse(arrayList7);
            ie0.a.d(weImageView, arrayList7.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(weImageView, "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean zB = kotlin.jvm.internal.o.b(ix0Var.f401937g, nt0.w1.s());
        LinkedList interaction_label_list = ix0Var.f401947t;
        kotlin.jvm.internal.o.f(interaction_label_list, "interaction_label_list");
        ArrayList arrayList8 = new ArrayList();
        for (Object obj : interaction_label_list) {
            int integer = ((p61) obj).getInteger(1);
            com.tencent.mm.plugin.finder.assist.c3 c3Var = com.tencent.mm.plugin.finder.assist.c3.f96574e;
            if (integer == 1) {
                arrayList8.add(obj);
            }
        }
        FinderInteractionLabelGroupView finderInteractionLabelGroupView = (FinderInteractionLabelGroupView) holder.n(R.id.e5y);
        if (finderInteractionLabelGroupView != null) {
            int i19 = !zB && (arrayList8.isEmpty() ^ true) ? 0 : 8;
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList9.add(Integer.valueOf(i19));
            Collections.reverse(arrayList9);
            ie0.a.d(finderInteractionLabelGroupView, arrayList9.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderInteractionLabelGroupView.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(finderInteractionLabelGroupView, "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (finderInteractionLabelGroupView.getVisibility() == 0) {
                finderInteractionLabelGroupView.a(arrayList8);
            }
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj2 : interaction_label_list) {
            int integer2 = ((p61) obj2).getInteger(1);
            com.tencent.mm.plugin.finder.assist.c3 c3Var2 = com.tencent.mm.plugin.finder.assist.c3.f96574e;
            if (integer2 == 2) {
                arrayList10.add(obj2);
            }
        }
        FinderInteractionLabelGroupView finderInteractionLabelGroupView2 = (FinderInteractionLabelGroupView) holder.n(R.id.rdn);
        if (finderInteractionLabelGroupView2 != null) {
            int i26 = !zB && (arrayList10.isEmpty() ^ true) ? 0 : 8;
            ArrayList arrayList11 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList11.add(Integer.valueOf(i26));
            Collections.reverse(arrayList11);
            ie0.a.d(finderInteractionLabelGroupView2, arrayList11.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderInteractionLabelGroupView2.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(finderInteractionLabelGroupView2, "com/tencent/mm/plugin/finder/convert/FinderFeedFavConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedFav;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (finderInteractionLabelGroupView2.getVisibility() == 0) {
                finderInteractionLabelGroupView2.a(arrayList10);
            }
        }
        n(item, holder, i16);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        com.tencent.mm.plugin.finder.assist.o3 o3Var = com.tencent.mm.plugin.finder.assist.o3.f96956f;
        o(itemView, item, holder, o3Var, x61.r0.CTRL_INDEX, 0);
        o(imageView, item, holder, o3Var, 8, 1);
        o(textView, item, holder, o3Var, 8, 2);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void n(sf2.b1 item, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderThanksButton finderThanksButton = (FinderThanksButton) holder.n(R.id.o5q);
        if (finderThanksButton == null) {
            return;
        }
        ix0 ix0Var = item.f355268d;
        kotlin.jvm.internal.o.g(ix0Var, "<this>");
        Integer numA = hl2.o.a();
        int iIntValue = numA != null ? numA.intValue() : ix0Var.f401945r;
        a20 a20Var = a20.f118939a;
        finderThanksButton.setVisibility((kotlin.jvm.internal.o.b(ix0Var.f401937g, nt0.w1.s()) || !(((Number) ((o32.g) ((oh5.n) a20.R9).getValue()).p()).intValue() == 1 || iIntValue == 1 || iIntValue == 2)) ? 8 : 0);
        if (finderThanksButton.getVisibility() == 8) {
            return;
        }
        String str = ix0Var.f401937g;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderFeedFavConvert", "favInfo.userName is null", null);
            return;
        }
        hl2.n nVar = new hl2.n(iIntValue, i16, null, null, null, null, null, null, null, null, TXLiveConstants.PUSH_EVT_ROOM_USERLIST, null);
        boolean z16 = ix0Var.f401944q == 1;
        FinderThanksButton.F(finderThanksButton, ah0.v.Y(item.f355269e), str, z16, 3, nVar, null, null, 0, null, null, 992, null);
        o(finderThanksButton, item, holder, com.tencent.mm.plugin.finder.assist.o3.f96955e, 8, z16 ? 4 : 3);
    }

    public final void o(View view, sf2.b1 b1Var, c75.s0 s0Var, com.tencent.mm.plugin.finder.assist.o3 o3Var, int i16, int i17) {
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, "profile_feed_like_tabulation");
        ((kq1.a) aVar.ae(view, i16, 25496)).da(view, new o7(this, b1Var, s0Var, o3Var, i17));
    }
}
