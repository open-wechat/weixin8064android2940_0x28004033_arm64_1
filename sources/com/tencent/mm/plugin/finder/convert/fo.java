package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class fo extends Cdo {

    /* renamed from: h, reason: collision with root package name */
    public final xn f97797h;

    /* renamed from: i, reason: collision with root package name */
    public final String f97798i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo(xn data) {
        super(R.layout.b3r, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f97797h = data;
        this.f97798i = "Finder.FinderMsgFingerLikeConvert";
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void q(c75.s0 holder, sf2.g gVar, int i16, List list) {
        String nickname;
        sf2.k3 item = (sf2.k3) gVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("username ");
        gl.dd ddVar = item.f355358d;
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
        com.tencent.mm.sdk.platformtools.m2.j(this.f97798i, sb6.toString(), null);
        View viewN = holder.n(R.id.a_4);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN2 = holder.n(R.id.knh);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
        View viewN5 = holder.n(R.id.i1r);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewN5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN5.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_refContent);
        int i19 = this.f97797h.f99265a;
        Context context = holder.f20431e;
        if (i19 == 1 && ((int) ddVar.field_objectType) == 2 && !z17) {
            View viewN6 = holder.n(R.id.i1v);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN7 = holder.n(R.id.i1y);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN7, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN7.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN7, "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) holder.n(R.id.ju_)).setText(context.getString(R.string.epm));
        } else {
            View viewN8 = holder.n(R.id.i1v);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewN8, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN8.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewN8, "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN9 = holder.n(R.id.i1y);
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewN9, arrayList7.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN9.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewN9, "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN10 = holder.n(R.id.f42362jt2);
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewN10, arrayList8.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN10.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewN10, "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN11 = holder.n(R.id.i1r);
        kotlin.jvm.internal.o.e(viewN11, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        ((WeImageView) viewN11).setLayerPaint(null);
        View viewN12 = holder.n(R.id.i1r);
        kotlin.jvm.internal.o.e(viewN12, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        ((WeImageView) viewN12).setIconColor(0);
        TextView textView = (TextView) holder.n(R.id.f42362jt2);
        WeImageView weImageView = (WeImageView) holder.n(R.id.i1r);
        pp2.w5 w5Var = (pp2.w5) bv4.n0.c(pp2.w5.class);
        kotlin.jvm.internal.o.d(weImageView);
        kotlin.jvm.internal.o.d(textView);
        pp2.s5 s5Var = new pp2.s5();
        String field_content = ddVar.field_content;
        kotlin.jvm.internal.o.f(field_content, "field_content");
        s5Var.f329580b = field_content;
        s5Var.f329581c = ddVar.field_forceUseContent != 0;
        s5Var.f329579a = true;
        ((jk2.m0) w5Var).fa(weImageView, textView, s5Var);
        y(holder, ddVar, 3);
        if (z17) {
            View viewN13 = holder.n(R.id.lqv);
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(viewN13, arrayList9.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN13.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewN13, "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_replayNickname)) {
                TextView textView2 = (TextView) holder.n(R.id.f42366ju0);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str4 = ddVar.field_refContent;
                ((w90.e) xVar).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str4));
            } else {
                TextView textView3 = (TextView) holder.n(R.id.f42366ju0);
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                String string = context.getString(R.string.epv, ddVar.field_replayNickname, ddVar.field_refContent);
                ((w90.e) xVar2).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
            }
        } else {
            View viewN14 = holder.n(R.id.lqv);
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(viewN14, arrayList10.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN14.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewN14, "com/tencent/mm/plugin/finder/convert/FinderMsgFingerLikeConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerLike;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN15 = holder.n(R.id.o78);
        kotlin.jvm.internal.o.f(viewN15, "getView(...)");
        View viewN16 = holder.n(R.id.o48);
        kotlin.jvm.internal.o.f(viewN16, "getView(...)");
        A(ddVar, (ImageView) viewN15, (TextView) viewN16);
        View viewN17 = holder.n(R.id.jtj);
        if (viewN17 != null) {
            viewN17.setTag(R.id.e79, item.a());
            FinderContact finderContact = ddVar.field_authorContact;
            if (finderContact == null || (nickname = finderContact.getNickname()) == null) {
                nickname = "";
            }
            viewN17.setTag(R.id.e5k, nickname);
            String str5 = ddVar.field_refContent;
            if (str5 == null) {
                str5 = "";
            }
            viewN17.setTag(R.id.e77, str5);
            String str6 = ddVar.field_replayNickname;
            viewN17.setTag(R.id.e7f, str6 == null ? "" : str6);
        }
    }
}
