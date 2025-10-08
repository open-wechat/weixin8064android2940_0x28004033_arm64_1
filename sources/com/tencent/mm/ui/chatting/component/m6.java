package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.ui.conversation.ServiceNotifyConversationUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class m6 extends com.tencent.mm.ui.ub {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l6 f187769e;

    public m6(l6 l6Var) {
        this.f187769e = l6Var;
    }

    @Override // com.tencent.mm.ui.ub
    public void c(MenuItem menuItem) throws ClassNotFoundException {
        mw0.i iVarA;
        String strC;
        String str = pz4.o0.f332003b;
        int itemId = menuItem.getItemId();
        int i16 = 7;
        l6 l6Var = this.f187769e;
        if (itemId == 4) {
            Intent intent = new Intent();
            if (l6Var.o0()) {
                intent.putExtra("detail_username", l6Var.f187714e);
                intent.putExtra("Search_Scene", 3);
            } else {
                intent.putExtra("Search_Scene", 1);
                i16 = 1;
            }
            intent.putExtra("service_notify_session_id", str);
            q10.q qVar = (q10.q) bv4.n0.c(q10.q.class);
            Activity activityG = l6Var.f186947d.g();
            ((o10.u) qVar).getClass();
            es2.n.p(activityG, ".ui.FTSServiceNotifyUI", intent);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23903, Integer.valueOf(i16), Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), null, 0, str);
            return;
        }
        if (menuItem.getItemId() == 5) {
            if (!l6Var.o0()) {
                Intent intent2 = new Intent(l6Var.f186947d.g(), (Class<?>) ServiceNotifyConversationUI.class);
                Activity activityG2 = l6Var.f186947d.g();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(activityG2, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/ChattingServiceNotifyComponent$1", "onRealClick", "(Landroid/view/MenuItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activityG2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(activityG2, "com/tencent/mm/ui/chatting/component/ChattingServiceNotifyComponent$1", "onRealClick", "(Landroid/view/MenuItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21825, 1, null, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), null, null, 0, 0, 0, 0, str);
                return;
            }
            String str2 = l6Var.f187714e;
            if (com.tencent.mm.storage.d3.z3(str2)) {
                iVarA = mw0.l.f307374a.a("name_wxa");
                h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(str2);
                if (b5VarDa != null) {
                    strC = b5VarDa.field_nickname;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingServiceNotifyComponent", "attrs is null", null);
                    strC = null;
                }
            } else {
                iVarA = mw0.l.f307374a.a("name_biz");
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                strC = nt0.x1.c(str2);
            }
            String str3 = strC;
            if (iVarA != null) {
                iVarA.c(l6Var.f186947d.g(), 4, str2, str3, str);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingServiceNotifyComponent", "service is null", null);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21825, 7, str2, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), null, null, 0, 0, 0, Integer.valueOf(com.tencent.mm.ui.chatting.viewitems.pi.c(str2)), str);
        }
    }
}
