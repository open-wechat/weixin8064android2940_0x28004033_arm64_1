package tc3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a implements c {
    @Override // tc3.c
    public boolean a(Context context, Intent intent) {
        o.g(context, "context");
        o.g(intent, "intent");
        Intent intent2 = new Intent(intent);
        intent2.setClass(context, NfcWebViewUI.class);
        intent2.addFlags(536870912);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/nfc_open/logic/BusCardRechargeNfcProcessor", "process", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/nfc_open/logic/BusCardRechargeNfcProcessor", "process", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        } catch (Exception unused) {
            m2.j("MicroMsg.Nfc.BusCardRechargeNfcProcessor", "process, intent to start NfcWebViewUI is unavailable", null);
            return false;
        }
    }

    @Override // tc3.c
    public String getName() {
        return "BusCardRecharge";
    }

    @Override // tc3.c
    public int getPriority() {
        return Integer.MAX_VALUE;
    }
}
