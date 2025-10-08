package xy2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.StartIPCallEvent;
import com.tencent.mm.plugin.ipcall.ui.IPCallDialUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import dl.lx;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        StartIPCallEvent startIPCallEvent = (StartIPCallEvent) iEvent;
        if (startIPCallEvent instanceof StartIPCallEvent) {
            Intent intent = new Intent(a3.f181960a, (Class<?>) IPCallDialUI.class);
            intent.setFlags(268435456);
            intent.putExtra("IPCallTalkUI_contactId", startIPCallEvent.f52197g.f213545a);
            lx lxVar = startIPCallEvent.f52197g;
            intent.putExtra("IPCallTalkUI_countryCode", lxVar.f213546b);
            intent.putExtra("IPCallTalkUI_nickname", lxVar.f213548d);
            intent.putExtra("IPCallTalkUI_phoneNumber", lxVar.f213547c);
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/model/listener/StartIPCallListener", "callback", "(Lcom/tencent/mm/autogen/events/StartIPCallEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/ipcall/model/listener/StartIPCallListener", "callback", "(Lcom/tencent/mm/autogen/events/StartIPCallEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return false;
    }
}
