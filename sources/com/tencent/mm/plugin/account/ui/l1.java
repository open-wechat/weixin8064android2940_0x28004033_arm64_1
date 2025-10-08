package com.tencent.mm.plugin.account.ui;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.hc4;

/* loaded from: classes4.dex */
public final class l1 {
    public l1(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Activity ui6, Intent intent) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (com.tencent.mm.sdk.platformtools.w4.u(ui6)) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(ui6, ui6.getString(R.string.ggc), false, 0, null);
            hc4 hc4Var = hc4.kMobileType_Mask;
            k1 k1Var = new k1(r3VarG, ui6, intent);
            uz0.n nVar = uz0.n.f376999a;
            kotlinx.coroutines.l.d(us4.m.f375432a, kotlinx.coroutines.p1.f293214a, null, new uz0.m(k1Var, ui6, hc4Var, null), 2, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GateWayMobileUI", "tryStartGateWayActivity isMobileEnabled false! skip", null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(ui6, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/GateWayMobileUI$Companion", "tryStartGateWayActivity", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ui6.startActivity((Intent) arrayList.get(0));
        ie0.a.f(ui6, "com/tencent/mm/plugin/account/ui/GateWayMobileUI$Companion", "tryStartGateWayActivity", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
