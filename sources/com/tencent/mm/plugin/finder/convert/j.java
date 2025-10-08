package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderInteractionLabelGroupView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.p61;

/* loaded from: classes2.dex */
public final class j extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.du_;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        sf2.x item = (sf2.x) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ein);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        gl.dd ddVar = item.f355358d;
        String str = ddVar.field_username;
        String strQ4 = ddVar.field_nickname;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            strQ4 = dz0.pa.q4((dz0.pa) mVarC, str == null ? "" : str, strQ4 == null ? "" : strQ4, false, 4, null);
        } else if (strQ4 == null) {
            strQ4 = "";
        }
        ((w90.e) xVar).getClass();
        Context context = holder.f20431e;
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strQ4));
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        FlexboxLayout.LayoutParams layoutParams2 = layoutParams instanceof FlexboxLayout.LayoutParams ? (FlexboxLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.f25823i = (int) textView.getPaint().measureText(j42.q0.e(textView.getText().toString(), 4));
        }
        ImageView imageView = (ImageView) holder.n(R.id.eii);
        oe2.w wVar = new oe2.w(ddVar.field_headUrl, null, 2, null);
        int i18 = ddVar.field_extFlag;
        int i19 = i18 & 2;
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (i19 == 0 && (i18 & 1) == 0) {
            fj0.d dVarL = p1Var.l();
            kotlin.jvm.internal.o.d(imageView);
            dVarL.c(wVar, imageView, p1Var.h(oe2.o1.f319033o));
        } else {
            fj0.d dVarA = p1Var.a();
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
        }
        int i26 = ddVar.field_createTime;
        if (i26 != 0) {
            String strN = com.tencent.mm.plugin.finder.assist.w2.n(context, i26 * 1000);
            TextView textView2 = (TextView) holder.n(R.id.o7z);
            textView2.setText(strN);
            textView2.setVisibility(0);
        }
        View viewN = holder.n(R.id.r4b);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderAggregatedMsgConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderAggregatedMsg;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderAggregatedMsgConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderAggregatedMsg;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LinkedList list2 = ddVar.field_svrMention.getList(55);
        kotlin.jvm.internal.o.f(list2, "getInteraction_label_list(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            int integer = ((p61) obj).getInteger(1);
            com.tencent.mm.plugin.finder.assist.c3 c3Var = com.tencent.mm.plugin.finder.assist.c3.f96574e;
            if (integer == 1) {
                arrayList2.add(obj);
            }
        }
        FinderInteractionLabelGroupView finderInteractionLabelGroupView = (FinderInteractionLabelGroupView) holder.n(R.id.e5y);
        if (finderInteractionLabelGroupView != null) {
            int i27 = arrayList2.isEmpty() ^ true ? 0 : 8;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(i27));
            Collections.reverse(arrayList3);
            ie0.a.d(finderInteractionLabelGroupView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderAggregatedMsgConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderAggregatedMsg;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderInteractionLabelGroupView.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(finderInteractionLabelGroupView, "com/tencent/mm/plugin/finder/convert/FinderAggregatedMsgConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderAggregatedMsg;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (finderInteractionLabelGroupView.getVisibility() == 0) {
                finderInteractionLabelGroupView.a(arrayList2);
            }
        }
        LinkedList list3 = ddVar.field_svrMention.getList(55);
        kotlin.jvm.internal.o.f(list3, "getInteraction_label_list(...)");
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list3) {
            int integer2 = ((p61) obj2).getInteger(1);
            com.tencent.mm.plugin.finder.assist.c3 c3Var2 = com.tencent.mm.plugin.finder.assist.c3.f96574e;
            if (integer2 == 2) {
                arrayList4.add(obj2);
            }
        }
        FinderInteractionLabelGroupView finderInteractionLabelGroupView2 = (FinderInteractionLabelGroupView) holder.n(R.id.rdn);
        if (finderInteractionLabelGroupView2 != null) {
            int i28 = arrayList4.isEmpty() ^ true ? 0 : 8;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(Integer.valueOf(i28));
            Collections.reverse(arrayList5);
            ie0.a.d(finderInteractionLabelGroupView2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderAggregatedMsgConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderAggregatedMsg;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderInteractionLabelGroupView2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(finderInteractionLabelGroupView2, "com/tencent/mm/plugin/finder/convert/FinderAggregatedMsgConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderAggregatedMsg;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (finderInteractionLabelGroupView2.getVisibility() == 0) {
                finderInteractionLabelGroupView2.a(arrayList4);
            }
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
