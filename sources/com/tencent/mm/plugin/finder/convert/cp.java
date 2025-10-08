package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.MentionEllipsizeTextView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.x82;

/* loaded from: classes2.dex */
public final class cp extends Cdo {

    /* renamed from: h, reason: collision with root package name */
    public final String f97559h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp(xn data) {
        super(R.layout.b3v, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f97559h = "Finder.FinderMsgThankConvert";
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void q(c75.s0 holder, sf2.g gVar, int i16, List list) {
        String nickname;
        sf2.l3 item = (sf2.l3) gVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        gl.dd ddVar = item.f355358d;
        oe2.w wVar = new oe2.w(ddVar.field_headUrl, null, 2, null);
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
        com.tencent.mm.sdk.platformtools.m2.j(this.f97559h, sb6.toString(), null);
        int i17 = ddVar.field_extFlag;
        int i18 = i17 & 2;
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (i18 == 0 && (i17 & 1) == 0) {
            fj0.d dVarL = p1Var.l();
            View viewN = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            dVarL.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319033o));
        } else {
            fj0.d dVarA = p1Var.a();
            View viewN2 = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN2, "getView(...)");
            dVarA.c(wVar, (ImageView) viewN2, p1Var.h(oe2.o1.f319029h));
        }
        MentionEllipsizeTextView mentionEllipsizeTextView = (MentionEllipsizeTextView) holder.n(R.id.f42362jt2);
        String str4 = ddVar.field_content;
        bv4.m mVarC = bv4.n0.c(pp2.w5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        kotlin.jvm.internal.o.d(str4);
        mentionEllipsizeTextView.setText(pp2.w5.u5((pp2.w5) mVarC, str4, (int) mentionEllipsizeTextView.getTextSize(), false, null, 0, null, 60, null));
        if (com.tencent.mm.sdk.platformtools.x8.K0(ddVar.M())) {
            View viewN3 = holder.n(R.id.o78);
            if (viewN3 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(viewN3, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgThankConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerThank;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderMsgThankConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerThank;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View viewN4 = holder.n(R.id.o78);
            if (viewN4 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgThankConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerThank;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderMsgThankConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFingerThank;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN5 = holder.n(R.id.o78);
            kotlin.jvm.internal.o.f(viewN5, "getView(...)");
            View viewN6 = holder.n(R.id.o48);
            kotlin.jvm.internal.o.f(viewN6, "getView(...)");
            A(ddVar, (ImageView) viewN5, (TextView) viewN6);
        }
        com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        if (!com.tencent.mm.ui.oj.y() && !com.tencent.mm.ui.oj.Q()) {
            com.tencent.mm.ui.oj.A();
        }
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        Context context = holder.f20431e;
        is4.a.p(context, R.dimen.f36544dp);
        View viewN7 = holder.n(R.id.o78);
        if (viewN7 != null && viewN7.getVisibility() == 0) {
            is4.a.p(context, R.dimen.f36476bw);
        }
        View viewN8 = holder.n(R.id.jtg);
        if (viewN8 != null) {
            viewN8.setTag(R.id.e79, item.a());
            FinderContact finderContact = ddVar.field_authorContact;
            if (finderContact == null || (nickname = finderContact.getNickname()) == null) {
                nickname = "";
            }
            viewN8.setTag(R.id.e5k, nickname);
            String str6 = ddVar.field_content;
            if (str6 == null) {
                str6 = "";
            }
            viewN8.setTag(R.id.f40985e75, str6);
            String str7 = ddVar.field_refContent;
            if (str7 == null) {
                str7 = "";
            }
            viewN8.setTag(R.id.e77, str7);
            String str8 = ddVar.field_replayNickname;
            viewN8.setTag(R.id.e7f, str8 != null ? str8 : "");
        }
        boolean z17 = item.f355359e;
        View viewN9 = holder.n(R.id.f42362jt2);
        x82 x82Var = ddVar.field_thankInfo;
        int integer = x82Var != null ? x82Var.getInteger(1) : 0;
        if (z17) {
            if (integer == 1) {
                kotlin.jvm.internal.o.d(viewN9);
                s65.a1.h(viewN9, new ap(ddVar));
            } else if (integer != 3) {
                kotlin.jvm.internal.o.d(viewN9);
                s65.a1.h(viewN9, null);
            } else {
                kotlin.jvm.internal.o.d(viewN9);
                s65.a1.h(viewN9, new bp(ddVar));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void s(c75.s0 holder, sf2.g gVar) {
        sf2.l3 item = (sf2.l3) gVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.s(holder, item);
        z(holder, s65.x.a(holder.f20431e, 0.0f));
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void t(c75.s0 holder, sf2.g gVar) {
        sf2.l3 item = (sf2.l3) gVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.t(holder, item);
        z(holder, s65.x.a(holder.f20431e, 12.0f));
    }
}
