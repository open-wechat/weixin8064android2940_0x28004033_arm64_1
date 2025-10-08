package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;
import java.util.List;
import wq4.jq1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class t50 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ jq1 f113193d;

    /* renamed from: e */
    public final /* synthetic */ u50 f113194e;

    /* renamed from: f */
    public final /* synthetic */ v50 f113195f;

    public t50(jq1 jq1Var, u50 u50Var, v50 v50Var) {
        this.f113193d = jq1Var;
        this.f113194e = u50Var;
        this.f113195f = v50Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderContact finderContact;
        LinkedList list;
        jq1 jq1Var = this.f113193d;
        th1 th1Var = jq1Var.f402618d;
        boolean z16 = (th1Var == null || (list = th1Var.getList(11)) == null || list.isEmpty()) ? false : true;
        u50 u50Var = this.f113194e;
        if (!z16) {
            u50Var.f113287i.setText("");
            u50Var.f113287i.setVisibility(8);
            String str = u50Var.f113282d;
            StringBuilder sb6 = new StringBuilder();
            sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
            sb6.append(" badge_infos is empty!");
            String string = sb6.toString();
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
            u50Var.itemView.setTag(R.id.e6j, "");
            return;
        }
        Object parent = u50Var.f113287i.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        int width = ((View) parent).getWidth() - u50Var.f113284f.getWidth();
        ud2.c1 c1Var = ud2.c1.f372194a;
        TextView textView = u50Var.f113287i;
        Context context = u50Var.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        th1 th1Var2 = jq1Var.f402618d;
        LinkedList list2 = th1Var2 != null ? th1Var2.getList(11) : null;
        int[] iArr = {2, 4, 5, 10, 13, 14, 17, 15, 16, 12};
        md2.n4 n4Var = this.f113195f.f113390d;
        u50Var.getClass();
        int iOrdinal = n4Var.ordinal();
        oh5.l lVarC = ud2.c1.c(c1Var, textView, context, " ", list2, iArr, iOrdinal != 1 ? iOrdinal != 2 ? ud2.g2.f372234i : ud2.g2.f372233h : ud2.g2.f372232g, null, 4, Integer.valueOf(width), null, 576, null);
        TextView textView2 = u50Var.f113287i;
        Object obj = lVarC.f319907d;
        textView2.setText((CharSequence) obj);
        u50Var.f113287i.setVisibility(0);
        if (((List) lVarC.f319908e).isEmpty()) {
            zd2.p0 p0Var = zd2.v0.f444116j6;
            LinkedList list3 = th1Var.getList(11);
            StringBuilder sb7 = new StringBuilder();
            FinderContact finderContact2 = (FinderContact) th1Var.getCustom(0);
            sb7.append(finderContact2 != null ? finderContact2.getNickname() : null);
            sb7.append(",setUserItem");
            p0Var.b(list3, sb7.toString());
        }
        u50Var.itemView.setTag(R.id.e6j, obj);
    }
}
