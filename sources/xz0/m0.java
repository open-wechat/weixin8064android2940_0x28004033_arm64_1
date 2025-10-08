package xz0;

import android.content.Intent;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.au;
import rz0.v1;

/* loaded from: classes7.dex */
public class m0 extends com.tencent.mm.sdk.event.n {
    public m0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        au auVar = ((SetLocalQQMobileEvent) iEvent).f52108g;
        Intent intent = auVar.f212339a;
        String str = auVar.f212340b;
        if (intent == null || str == null || str.length() == 0) {
            m2.e("MicroMsg.AccountSyncUtil", "setLocalQQMobile fail, intent = " + intent + ", username = " + str, null);
            return false;
        }
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        v1 v1VarH = nz0.k.sa().h(str);
        if (v1VarH != null) {
            intent.putExtra("Contact_Uin", v1VarH.f351030a);
            intent.putExtra("Contact_QQNick", v1VarH.c());
        }
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        rz0.a aVarG = nz0.k.aa().g(str);
        if (aVarG == null) {
            return false;
        }
        intent.putExtra("Contact_Mobile_MD5", aVarG.e());
        return false;
    }
}
