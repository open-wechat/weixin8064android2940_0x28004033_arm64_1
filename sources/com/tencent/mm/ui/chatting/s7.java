package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes7.dex */
public class s7 implements View.OnClickListener {
    public s7(t7 t7Var) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingSportFooterHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m14.g.a(1);
        Set set = nt0.b2.f314095a;
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p("gh_43f2581f6fd6");
        if (p3VarP == null) {
            p3VarP = new com.tencent.mm.storage.p3();
            p3VarP.i2();
            p3VarP.e2("gh_43f2581f6fd6");
            z16 = true;
        } else {
            z16 = false;
        }
        p3VarP.u1(System.currentTimeMillis());
        if (z16) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().I(p3VarP);
        } else {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().Y(p3VarP, "gh_43f2581f6fd6");
        }
        Intent intent = new Intent();
        intent.putExtra("key_is_latest", true);
        intent.putExtra("rank_id", "#");
        intent.putExtra("key_only_show_latest_rank", true);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        intent.putExtra("app_username", nt0.x1.c("gh_43f2581f6fd6"));
        intent.putExtra("device_type", 1);
        oq4.l.j(view.getContext(), "exdevice", ".ui.ExdeviceRankInfoUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingSportFooterHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
