package pb0;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.EntryWalletLedgerEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.z4;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        EntryWalletLedgerEvent event = (EntryWalletLedgerEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        z4 z4Var = event.f51459g;
        WeakReference weakReference = z4Var.f214703b;
        if (weakReference == null || weakReference.get() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletLedger", "callback contextRef is null", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLedger", "receive talker:%s", z4Var.f214702a);
        Intent intent = new Intent();
        intent.putExtra("key_talker", z4Var.f214702a);
        Object obj = z4Var.f214703b.get();
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.content.Context");
        oq4.l.j((Context) obj, "wallet_core", ".ui.ledger.WalletLedgerMainUI", intent, null);
        return true;
    }
}
