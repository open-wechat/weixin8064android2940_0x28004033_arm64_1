package bh3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes6.dex */
public class d4 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ ReadMailUI f15971d;

    public d4(ReadMailUI readMailUI) {
        this.f15971d = readMailUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        ReadMailUI readMailUI = this.f15971d;
        if (readMailUI.isFinishing() || readMailUI.isDestroyed() || iPCString == null || x8.K0(iPCString.f64406d)) {
            return;
        }
        String str = iPCString.f64406d;
        xg3.b0 b0Var = null;
        Map mapC = da.c(str, "msg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MailMsgHelper", "parse fail, maps is null", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MailMsgHelper", "parse mail msg %s", str);
            b0Var = new xg3.b0();
            b0Var.f423394a = (String) mapC.get(".msg.pushmail.mailid");
            b0Var.f423395b = (String) mapC.get(".msg.pushmail.content.date");
            b0Var.f423396c = (String) mapC.get(".msg.pushmail.content.subject");
            int iO = x8.O((String) mapC.get(".msg.pushmail.content.fromlist.$count"), 0);
            int iO2 = x8.O((String) mapC.get(".msg.pushmail.content.tolist.$count"), 0);
            int iO3 = x8.O((String) mapC.get(".msg.pushmail.content.cclist.$count"), 0);
            for (int i16 = 0; i16 < iO; i16++) {
                Bundle bundle = new Bundle();
                String str2 = ".msg.pushmail.content.fromlist.item";
                if (i16 > 0) {
                    str2 = ".msg.pushmail.content.fromlist.item" + i16;
                }
                bundle.putString(oa.b.ITEM_NAME, (String) mapC.get(str2 + ".name"));
                bundle.putString("item_addr", (String) mapC.get(str2 + ".addr"));
                b0Var.f423397d.add(bundle);
            }
            for (int i17 = 0; i17 < iO2; i17++) {
                Bundle bundle2 = new Bundle();
                String str3 = ".msg.pushmail.content.tolist.item";
                if (i17 > 0) {
                    str3 = ".msg.pushmail.content.tolist.item" + i17;
                }
                bundle2.putString(oa.b.ITEM_NAME, (String) mapC.get(str3 + ".name"));
                bundle2.putString("item_addr", (String) mapC.get(str3 + ".addr"));
                b0Var.f423398e.add(bundle2);
            }
            for (int i18 = 0; i18 < iO3; i18++) {
                Bundle bundle3 = new Bundle();
                String str4 = ".msg.pushmail.content.cclist.item";
                if (i18 > 0) {
                    str4 = ".msg.pushmail.content.cclist.item" + i18;
                }
                bundle3.putString(oa.b.ITEM_NAME, (String) mapC.get(str4 + ".name"));
                bundle3.putString("item_addr", (String) mapC.get(str4 + ".addr"));
                b0Var.f423399f.add(bundle3);
            }
        }
        readMailUI.f145713g = b0Var;
        if (b0Var != null) {
            com.tencent.mm.sdk.platformtools.x3.h(new n3(this));
        }
    }
}
