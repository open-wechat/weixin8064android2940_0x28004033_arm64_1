package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class ko extends Cdo {

    /* renamed from: h, reason: collision with root package name */
    public final String f98206h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko(xn data) {
        super(R.layout.b3o, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f98206h = "Finder.FinderMsgFollowConvert";
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void q(c75.s0 holder, sf2.g gVar, int i16, List list) {
        sf2.o3 item = (sf2.o3) gVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        String strA = item.a();
        View viewN = holder.n(R.id.kne);
        gl.dd ddVar = item.f355358d;
        int i17 = ddVar.D0() ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewApplyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollowApplyAccept;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewApplyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollowApplyAccept;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN2 = holder.n(R.id.kdy);
        int i18 = ddVar.D0() ? 8 : 0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i18));
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewApplyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollowApplyAccept;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewApplyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollowApplyAccept;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean zD0 = ddVar.D0();
        Context context = holder.f20431e;
        if (zD0) {
            ((TextView) holder.n(R.id.obc)).setText(context.getString(R.string.cxt, com.tencent.mm.plugin.finder.assist.w2.h(ddVar.field_aggregatedContacts.getInteger(1))));
            TextView textView = (TextView) holder.n(R.id.f42362jt2);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strA));
            return;
        }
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
        sb6.append(str3 != null ? str3 : "");
        sb6.append(" flag ");
        sb6.append(ddVar.field_extFlag);
        sb6.append(" content ");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.G1(ddVar.field_content));
        sb6.append(" id ");
        sb6.append(ddVar.field_id);
        sb6.append(" time ");
        sb6.append(ddVar.field_createTime);
        com.tencent.mm.sdk.platformtools.m2.j(this.f98206h, sb6.toString(), null);
        View viewN3 = holder.n(R.id.a_4);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewApplyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollowApplyAccept;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewApplyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollowApplyAccept;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN4 = holder.n(R.id.knh);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewApplyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollowApplyAccept;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewApplyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollowApplyAccept;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oe2.w wVar = new oe2.w(ddVar.field_headUrl, null, 2, null);
        TextView textView2 = (TextView) holder.n(R.id.f42503ke0);
        int i19 = ddVar.field_extFlag;
        int i26 = i19 & 2;
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (i26 == 0 && (i19 & 1) == 0) {
            fj0.d dVarL = p1Var.l();
            View viewN5 = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN5, "getView(...)");
            dVarL.c(wVar, (ImageView) viewN5, p1Var.h(oe2.o1.f319033o));
        } else {
            fj0.d dVarA = p1Var.a();
            View viewN6 = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN6, "getView(...)");
            dVarA.c(wVar, (ImageView) viewN6, p1Var.h(oe2.o1.f319029h));
        }
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strA));
        ((TextView) holder.n(R.id.kdz)).setText(context.getString(R.string.epe));
    }
}
