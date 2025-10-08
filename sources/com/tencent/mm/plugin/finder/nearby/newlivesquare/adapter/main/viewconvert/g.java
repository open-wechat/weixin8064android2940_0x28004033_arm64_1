package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import pp2.la;
import wq4.a91;
import wq4.b91;
import wq4.mj;

/* loaded from: classes2.dex */
public class g extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.c6f;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        ug2.f item = (ug2.f) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        b91 b91Var = item.f372842d;
        LinkedList anchor = b91Var.f395371d;
        kotlin.jvm.internal.o.f(anchor, "anchor");
        a91 a91Var = (a91) ph5.n0.Y(anchor, 0);
        oh5.f0 f0Var3 = oh5.f0.f319900a;
        if (a91Var != null) {
            View viewFindViewById = holder.itemView.findViewById(R.id.ba7);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            n((ViewGroup) viewFindViewById, a91Var);
            f0Var = f0Var3;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            View viewFindViewById2 = holder.itemView.findViewById(R.id.ba7);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardAnchorItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/CardAnchorGroupData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardAnchorItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/CardAnchorGroupData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LinkedList anchor2 = b91Var.f395371d;
        kotlin.jvm.internal.o.f(anchor2, "anchor");
        a91 a91Var2 = (a91) ph5.n0.Y(anchor2, 1);
        if (a91Var2 != null) {
            View viewFindViewById3 = holder.itemView.findViewById(R.id.bab);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            n((ViewGroup) viewFindViewById3, a91Var2);
            f0Var2 = f0Var3;
        } else {
            f0Var2 = null;
        }
        if (f0Var2 == null) {
            View viewFindViewById4 = holder.itemView.findViewById(R.id.bab);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardAnchorItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/CardAnchorGroupData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardAnchorItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/CardAnchorGroupData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        kotlin.jvm.internal.o.f(anchor2, "anchor");
        a91 a91Var3 = (a91) ph5.n0.Y(anchor2, 2);
        if (a91Var3 != null) {
            View viewFindViewById5 = holder.itemView.findViewById(R.id.baa);
            kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
            n((ViewGroup) viewFindViewById5, a91Var3);
        } else {
            f0Var3 = null;
        }
        if (f0Var3 == null) {
            View viewFindViewById6 = holder.itemView.findViewById(R.id.baa);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById6, arrayList3.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardAnchorItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/CardAnchorGroupData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardAnchorItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/CardAnchorGroupData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void n(ViewGroup viewGroup, a91 a91Var) {
        oh5.f0 f0Var;
        FinderAuthInfo authInfo;
        FinderContact finderContact = a91Var.f394547d;
        if (finderContact != null) {
            viewGroup.setVisibility(0);
            ImageView imageView = (ImageView) viewGroup.findViewById(R.id.a_n);
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            String headUrl = finderContact.getHeadUrl();
            boolean z16 = x8.f182599a;
            if (headUrl == null) {
                headUrl = "";
            }
            oe2.w wVar = new oe2.w(headUrl, f40.X);
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String nickname = finderContact.getNickname();
            ((w90.e) xVar).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, nickname);
            TextView textView = (TextView) viewGroup.findViewById(R.id.f39760uk);
            textView.setText(spannableStringI);
            oj.o0(textView.getPaint(), 0.8f);
            mj mjVarB = b32.d.b(finderContact, false);
            if (mjVarB == null || (authInfo = b32.d.e(mjVarB)) == null) {
                authInfo = finderContact.getAuthInfo();
            }
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.g1 g1Var = b32.g1.f11555a;
            View viewFindViewById = viewGroup.findViewById(R.id.f40027a85);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            la.a(g1Var, (ImageView) viewFindViewById, authInfo, 0, 4, null);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.f39753uf);
            String str = a91Var.f394548e;
            if (str == null || str.length() == 0) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(a91Var.f394548e);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            viewGroup.setVisibility(8);
        }
    }
}
