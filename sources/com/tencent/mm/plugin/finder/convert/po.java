package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class po extends Cdo {

    /* renamed from: h, reason: collision with root package name */
    public final String f98581h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po(xn data) {
        super(R.layout.dtw, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f98581h = "Finder.FinderMsgHelpPromotionConvert";
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void q(c75.s0 holder, sf2.g gVar, int i16, List list) {
        String nickname;
        sf2.s3 item = (sf2.s3) gVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        gl.dd ddVar = item.f355358d;
        y(holder, ddVar, 5);
        StringBuilder sb6 = new StringBuilder("username ");
        String str = ddVar.field_username;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(" nickname ");
        String str2 = ddVar.field_nickname;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(" url ");
        String str3 = ddVar.field_headUrl;
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        sb6.append(" flag ");
        sb6.append(ddVar.field_extFlag);
        sb6.append(" content ");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.G1(ddVar.field_content));
        sb6.append(" id ");
        sb6.append(ddVar.field_id);
        sb6.append(" time ");
        sb6.append(ddVar.field_createTime);
        com.tencent.mm.sdk.platformtools.m2.j(this.f98581h, sb6.toString(), null);
        View viewN = holder.n(R.id.a_4);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgHelpPromotionConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgHelpPromotion;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgHelpPromotionConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgHelpPromotion;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN2 = holder.n(R.id.knh);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgHelpPromotionConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgHelpPromotion;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderMsgHelpPromotionConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgHelpPromotion;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oe2.w wVar = new oe2.w(ddVar.field_headUrl, null, 2, null);
        int i17 = ddVar.field_extFlag;
        int i18 = i17 & 2;
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (i18 == 0 && (i17 & 1) == 0) {
            fj0.d dVarL = p1Var.l();
            View viewN3 = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN3, "getView(...)");
            dVarL.c(wVar, (ImageView) viewN3, p1Var.h(oe2.o1.f319033o));
        } else {
            fj0.d dVarA = p1Var.a();
            View viewN4 = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN4, "getView(...)");
            dVarA.c(wVar, (ImageView) viewN4, p1Var.h(oe2.o1.f319029h));
        }
        boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_refContent);
        TextView textView = (TextView) holder.n(R.id.f42362jt2);
        textView.setVisibility(0);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str4 = ddVar.field_content;
        ((w90.e) xVar).getClass();
        Context context = holder.f20431e;
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str4));
        if (z17) {
            View viewN5 = holder.n(R.id.lqv);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgHelpPromotionConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgHelpPromotion;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderMsgHelpPromotionConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgHelpPromotion;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_replayNickname)) {
                TextView textView2 = (TextView) holder.n(R.id.f42366ju0);
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                String str5 = ddVar.field_refContent;
                ((w90.e) xVar2).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str5));
            } else {
                TextView textView3 = (TextView) holder.n(R.id.f42366ju0);
                x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                String string = context.getString(R.string.epv, ddVar.field_replayNickname, ddVar.field_refContent);
                ((w90.e) xVar3).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
            }
        } else {
            View viewN6 = holder.n(R.id.lqv);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgHelpPromotionConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgHelpPromotion;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/convert/FinderMsgHelpPromotionConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgHelpPromotion;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN7 = holder.n(R.id.o78);
        kotlin.jvm.internal.o.f(viewN7, "getView(...)");
        View viewN8 = holder.n(R.id.o48);
        kotlin.jvm.internal.o.f(viewN8, "getView(...)");
        A(ddVar, (ImageView) viewN7, (TextView) viewN8);
        View viewN9 = holder.n(R.id.ryb);
        if (viewN9 != null) {
            viewN9.setTag(R.id.e79, item.a());
            FinderContact finderContact = ddVar.field_authorContact;
            if (finderContact == null || (nickname = finderContact.getNickname()) == null) {
                nickname = "";
            }
            viewN9.setTag(R.id.e5k, nickname);
            String str6 = ddVar.field_refContent;
            if (str6 == null) {
                str6 = "";
            }
            viewN9.setTag(R.id.e77, str6);
            String str7 = ddVar.field_replayNickname;
            viewN9.setTag(R.id.e7f, str7 != null ? str7 : "");
        }
    }
}
