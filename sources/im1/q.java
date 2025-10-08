package im1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.GotoCardHomePageEvent;
import com.tencent.mm.plugin.card.ui.CardHomePageUI;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.plugin.card.ui.v3.CardHomePageV3UI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dl.bh;
import fm1.f0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import wq4.qr;

/* loaded from: classes4.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GotoCardHomePageEvent gotoCardHomePageEvent = (GotoCardHomePageEvent) iEvent;
        int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_CARD_ENTRANCE_SWITCH_INT_SYNC, 1)).intValue();
        int iIntValue2 = ((Integer) j1.u().d().m(y2.USERINFO_CARD_ENTRANCE_TRADE_AREA_INT_SYNC, 1)).intValue();
        boolean zBooleanValue = ((Boolean) j1.u().d().m(y2.USERINFO_CARD_ENTRANCE_SWITCH_V2_BOOLEAN_SYNC, Boolean.TRUE)).booleanValue();
        m2.j("GotoCardHomePageEventIListener", "goto card version: %s, trade area: %s, newVersion2: %s", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Boolean.valueOf(zBooleanValue));
        if (zBooleanValue) {
            if (gotoCardHomePageEvent.f51772g.f212420a != null) {
                bh bhVar = gotoCardHomePageEvent.f51772g;
                Intent intent = new Intent(bhVar.f212420a, (Class<?>) CardHomePageV3UI.class);
                Context context = bhVar.f212420a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/card/model/listener/GotoCardHomePageEventIListener", "callback", "(Lcom/tencent/mm/autogen/events/GotoCardHomePageEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/card/model/listener/GotoCardHomePageEventIListener", "callback", "(Lcom/tencent/mm/autogen/events/GotoCardHomePageEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                f0.a();
                if (bhVar.f212422c == 1) {
                    g0.INSTANCE.c(16322, 3);
                }
            }
        } else if (iIntValue2 == 2) {
            String str = (String) j1.u().d().m(y2.USERINFO_CARD_ENTRANCE_TRADE_AREA_INFO_STRING_SYNC, "");
            if (!x8.K0(str)) {
                try {
                    qr qrVar = (qr) new qr().parseFrom(str.getBytes(wk5.c.f393262c));
                    um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
                } catch (IOException e16) {
                    m2.n("GotoCardHomePageEventIListener", e16, "", new Object[0]);
                }
            }
        } else if (iIntValue != 1) {
            if (gotoCardHomePageEvent.f51772g.f212420a != null) {
                bh bhVar2 = gotoCardHomePageEvent.f51772g;
                Intent intent2 = new Intent(bhVar2.f212420a, (Class<?>) CardHomePageUI.class);
                intent2.putExtra("key_from_scene", 22);
                intent2.putExtra("key_home_page_from_scene", bhVar2.f212421b);
                Context context2 = bhVar2.f212420a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/card/model/listener/GotoCardHomePageEventIListener", "callback", "(Lcom/tencent/mm/autogen/events/GotoCardHomePageEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/card/model/listener/GotoCardHomePageEventIListener", "callback", "(Lcom/tencent/mm/autogen/events/GotoCardHomePageEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                f0.a();
                if (bhVar2.f212422c == 1) {
                    g0.INSTANCE.c(16322, 2);
                }
            }
            gotoCardHomePageEvent.f51773h.getClass();
        } else if (gotoCardHomePageEvent.f51772g.f212420a != null) {
            bh bhVar3 = gotoCardHomePageEvent.f51772g;
            Intent intent3 = new Intent(bhVar3.f212420a, (Class<?>) CardHomePageNewUI.class);
            Context context3 = bhVar3.f212420a;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent3);
            Collections.reverse(arrayList3);
            ie0.a.d(context3, arrayList3.toArray(), "com/tencent/mm/plugin/card/model/listener/GotoCardHomePageEventIListener", "callback", "(Lcom/tencent/mm/autogen/events/GotoCardHomePageEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(context3, "com/tencent/mm/plugin/card/model/listener/GotoCardHomePageEventIListener", "callback", "(Lcom/tencent/mm/autogen/events/GotoCardHomePageEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            f0.a();
            if (bhVar3.f212422c == 1) {
                g0.INSTANCE.c(16322, 3);
            }
        }
        jm1.n.f281040m.a(true);
        return true;
    }
}
