package tz4;

import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.component.l2;
import com.tencent.mm.ui.chatting.viewitems.cq;

/* loaded from: classes7.dex */
public final class n0 {
    public n0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(nx4.c ui6, cq holder) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.pluginsdk.ui.i0 i0Var = ((l2) ((hx4.f) ui6.f315255c.a(hx4.f.class))).f187701m;
        if (i0Var.f180420d) {
            holder.f190762p.setTextColor(i0Var.f180417a);
            holder.f190762p.setBackgroundResource(R.drawable.f37970cy4);
        } else {
            holder.f190762p.setTextColor(is4.a.d(ui6.g(), R.color.FG_1));
            holder.f190762p.setBackgroundResource(R.drawable.f37969mb);
        }
    }
}
