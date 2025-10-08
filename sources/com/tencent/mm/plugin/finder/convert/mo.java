package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.l61;

/* loaded from: classes2.dex */
public final class mo extends Cdo {

    /* renamed from: h, reason: collision with root package name */
    public final String f98348h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo(xn data) {
        super(R.layout.b3n, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f98348h = "Finder.FinderMsgFollowConvert";
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void q(c75.s0 holder, sf2.g gVar, int i16, List list) {
        sf2.m3 item = (sf2.m3) gVar;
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
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN2 = holder.n(R.id.kdy);
        int i18 = ddVar.D0() ? 8 : 0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i18));
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = (TextView) holder.n(R.id.f42503ke0);
        boolean zD0 = ddVar.D0();
        String str = this.f98348h;
        Context context = holder.f20431e;
        if (zD0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "overlap " + ddVar.E0() + " content " + com.tencent.mm.sdk.platformtools.x8.G1(ddVar.field_content) + " id " + ddVar.field_id + " time " + ddVar.field_createTime, null);
            ((TextView) holder.n(R.id.obc)).setText(context.getString(R.string.cxt, com.tencent.mm.plugin.finder.assist.w2.h((long) ddVar.field_aggregatedContacts.getInteger(1))));
            TextView textView2 = (TextView) holder.n(R.id.f42362jt2);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strA));
        } else {
            StringBuilder sb6 = new StringBuilder("username ");
            String str2 = ddVar.field_username;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            sb6.append(str2);
            sb6.append(" nickname ");
            String str3 = ddVar.field_nickname;
            if (str3 == null) {
                str3 = "";
            }
            sb6.append(str3);
            sb6.append(" url ");
            String str4 = ddVar.field_headUrl;
            if (str4 == null) {
                str4 = "";
            }
            sb6.append(str4);
            sb6.append(" flag ");
            sb6.append(ddVar.field_extFlag);
            sb6.append(" content ");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.G1(ddVar.field_content));
            sb6.append(" id ");
            sb6.append(ddVar.field_id);
            sb6.append(" time ");
            sb6.append(ddVar.field_createTime);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            View viewN3 = holder.n(R.id.a_4);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN4 = holder.n(R.id.knh);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            oe2.w wVar = new oe2.w(ddVar.field_headUrl, null, 2, null);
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
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strA));
            String str5 = ddVar.field_content;
            if (str5 == null || str5.length() == 0) {
                ((TextView) holder.n(R.id.f42362jt2)).setText(context.getString(R.string.epg));
            } else {
                ((TextView) holder.n(R.id.f42362jt2)).setText(ddVar.field_content);
            }
        }
        View viewN7 = holder.n(R.id.k3l);
        viewN7.post(new lo(viewN7, holder.n(R.id.e_c), holder, (TextView) holder.n(R.id.o7z), textView, this));
        View viewN8 = holder.n(R.id.jth);
        if (viewN8 != null) {
            viewN8.setTag(R.id.e79, strA);
        }
        View viewN9 = holder.n(R.id.frp);
        StringBuilder sb7 = new StringBuilder("[show_finder_identity] ");
        sb7.append(ddVar.field_nickname);
        sb7.append(' ');
        l61 l61Var = ddVar.field_finderIdentity;
        sb7.append(l61Var != null ? Integer.valueOf(l61Var.getInteger(0)) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        if (((Number) a20.f118939a.J().p()).intValue() == 1) {
            l61 l61Var2 = ddVar.field_finderIdentity;
            if (l61Var2 != null && l61Var2.getInteger(0) == 1) {
                if (viewN9 == null) {
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewN9, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "refreshFinderUsername", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN9.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewN9, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "refreshFinderUsername", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
        if (viewN9 == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewN9, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "refreshFinderUsername", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN9.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewN9, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowNewConvert", "refreshFinderUsername", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgFollow;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
