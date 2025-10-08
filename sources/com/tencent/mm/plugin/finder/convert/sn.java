package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.MentionEllipsizeTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class sn extends Cdo {

    /* renamed from: h, reason: collision with root package name */
    public final xn f98845h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f98846i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn(xn data, di5.l lVar) {
        super(R.layout.e66, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f98845h = data;
        this.f98846i = lVar;
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo, com.tencent.mm.plugin.finder.convert.ov
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void h(c75.s0 holder, sf2.i3 item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        gl.dd ddVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        View viewN = holder.n(R.id.sie);
        gl.dd ddVar2 = item.f355358d;
        if (viewN == null) {
            ddVar = ddVar2;
        } else if (ddVar2.field_type == 39) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMsgBulletConvert", "bullet liked no operateLayout", null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ddVar = ddVar2;
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "bindOperateLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "bindOperateLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ddVar = ddVar2;
            if (ah0.v.y(ddVar.field_extFlag, 256)) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderMsgBulletConvert", "bullet invalid", null);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "bindOperateLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "bindOperateLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                holder.n(R.id.f42924lz3).setOnClickListener(new qn(this, item));
                View viewN2 = holder.n(R.id.i1c);
                WeImageView weImageView = (WeImageView) holder.n(R.id.i1m);
                boolean zY = ah0.v.y(ddVar.field_extFlag, 128);
                Context context = holder.f20431e;
                if (zY) {
                    weImageView.setImageResource(R.raw.icons_filled_good);
                    weImageView.setIconColor(context.getResources().getColor(R.color.Red_100));
                    weImageView.setTag(R.id.qco, Boolean.TRUE);
                } else {
                    weImageView.setImageResource(R.raw.icons_outlined_star_new);
                    weImageView.setIconColor(context.getResources().getColor(R.color.FG_0));
                    weImageView.setTag(R.id.qco, Boolean.FALSE);
                }
                viewN2.setOnClickListener(new rn(weImageView, this, holder, item));
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "bindOperateLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "bindOperateLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        int i18 = ddVar.field_extFlag;
        View viewN3 = holder.n(R.id.ctl);
        View viewN4 = holder.n(R.id.f42362jt2);
        View viewN5 = holder.n(R.id.sie);
        if (!ah0.v.y(i18, 256)) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "refreshStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "refreshStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal5 = je0.c.f279565a;
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewN4, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "refreshStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN4.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "refreshStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewN5, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "refreshStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN5.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "refreshStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(0);
        Collections.reverse(arrayList7);
        ie0.a.d(viewN3, arrayList7.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "refreshStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "refreshStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void q(c75.s0 holder, sf2.g gVar, int i16, List list) throws Resources.NotFoundException {
        sf2.i3 item = (sf2.i3) gVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        gl.dd ddVar = item.f355358d;
        oe2.w wVar = new oe2.w(ddVar.field_headUrl, null, 2, null);
        StringBuilder sb6 = new StringBuilder("username ");
        String str = ddVar.field_username;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String string = "";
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
        com.tencent.mm.sdk.platformtools.m2.j("FinderMsgBulletConvert", sb6.toString(), null);
        int i17 = ddVar.field_extFlag;
        int i18 = i17 & 2;
        oe2.p1 p1Var = oe2.p1.f319052a;
        boolean z17 = true;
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
        String str5 = str4 == null ? "" : str4;
        bv4.m mVarC = bv4.n0.c(pp2.w5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        mentionEllipsizeTextView.setText(pp2.w5.u5((pp2.w5) mVarC, str5, (int) mentionEllipsizeTextView.getTextSize(), false, null, 0, null, 60, null));
        mentionEllipsizeTextView.setVisibility(0);
        CharSequence text = mentionEllipsizeTextView.getText();
        if (text != null && text.length() != 0) {
            z17 = false;
        }
        if (z17) {
            int i19 = ddVar.field_type;
            if (i19 == 39) {
                string = mentionEllipsizeTextView.getContext().getResources().getString(R.string.np6);
            } else if (i19 != 40) {
                mentionEllipsizeTextView.setVisibility(8);
            } else {
                string = mentionEllipsizeTextView.getContext().getResources().getString(R.string.np7);
            }
            mentionEllipsizeTextView.setText(string);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_refContent)) {
            View viewN3 = holder.n(R.id.trj);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN3, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewN4 = holder.n(R.id.trj);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgBullet;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_replayNickname);
            Context context = holder.f20431e;
            if (zK0) {
                TextView textView = (TextView) holder.n(R.id.f42366ju0);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str6 = ddVar.field_refContent;
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str6));
            } else {
                TextView textView2 = (TextView) holder.n(R.id.f42366ju0);
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                String string2 = context.getString(R.string.epv, ddVar.field_replayNickname, ddVar.field_refContent);
                ((w90.e) xVar2).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string2));
            }
        }
        View viewN5 = holder.n(R.id.o78);
        kotlin.jvm.internal.o.f(viewN5, "getView(...)");
        View viewN6 = holder.n(R.id.o48);
        kotlin.jvm.internal.o.f(viewN6, "getView(...)");
        A(ddVar, (ImageView) viewN5, (TextView) viewN6);
    }
}
