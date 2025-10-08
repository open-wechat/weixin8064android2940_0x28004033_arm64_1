package wr;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.AccountExpiredEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.ui.AccountExpiredUI;
import f74.k8;
import java.util.ArrayList;
import java.util.Collections;
import nt0.kc;
import vj.i9;
import vj.k9;

/* loaded from: classes9.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AccountExpiredEvent accountExpiredEvent = (AccountExpiredEvent) iEvent;
        if (n7.f50969o == 0 && rg0.j1.d().f66676n && rg0.j1.b().n() && kc.c() - n7.f50970p > 60000) {
            Intent intent = new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) AccountExpiredUI.class);
            Intent intentPutExtra = intent.addFlags(268435456).addFlags(67108864).putExtra("key_errType", accountExpiredEvent.f51309g.f212452a);
            dl.c cVar = accountExpiredEvent.f51309g;
            intentPutExtra.putExtra("key_errCode", cVar.f212453b).putExtra("key_errMsg", cVar.f212454c);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/WorkerProfile", "callbackOfAccountExpiredEvent", "(Lcom/tencent/mm/autogen/events/AccountExpiredEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/app/WorkerProfile", "callbackOfAccountExpiredEvent", "(Lcom/tencent/mm/autogen/events/AccountExpiredEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            n7.f50970p = kc.c();
        }
        i9 i9VarMa = bv4.n0.c(k9.class) != null ? ((pa0.m4) ((k9) bv4.n0.c(k9.class))).Ma() : null;
        if (i9VarMa == null) {
            return true;
        }
        k8 k8Var = (k8) i9VarMa;
        if (!k8Var.cb()) {
            return true;
        }
        f74.v4.g("TingServicesImpl stop play onAccountReleased", null);
        k8Var.Zb();
        return true;
    }
}
