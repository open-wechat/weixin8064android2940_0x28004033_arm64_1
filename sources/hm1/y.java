package hm1;

import android.text.TextUtils;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gm1.t0;
import java.util.Map;
import rg0.j1;

/* loaded from: classes8.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f263343d;

    /* renamed from: e */
    public final /* synthetic */ p0 f263344e;

    public y(z zVar, String str, p0 p0Var) {
        this.f263343d = str;
        this.f263344e = p0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        nm1.g gVar;
        j1.b().c();
        if (t0.Ma().f254521o == null) {
            t0.Ma().f254521o = new nm1.h();
        }
        nm1.h hVar = t0.Ma().f254521o;
        String str = "" + this.f263344e.f66635a.f395294r;
        hVar.getClass();
        m2.j("MicroMsg.ShareCardMsgMgr", "sharecard onReceiveMsg msgId is " + str, null);
        String str2 = this.f263343d;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Map mapC = da.c(str2, "sysmsg", null);
        if (mapC == null) {
            gVar = null;
        } else {
            gVar = new nm1.g(hVar);
            String str3 = (String) mapC.get(".sysmsg.notifysharecard.state_flag");
            if (!TextUtils.isEmpty(str3) && um1.a0.y(str3)) {
                x8.O(str3, 0);
            }
            gVar.f312736a = (String) mapC.get(".sysmsg.notifysharecard.card_id");
        }
        if (gVar == null) {
            m2.e("MicroMsg.ShareCardMsgMgr", "card msg == null", null);
            return;
        }
        if (TextUtils.isEmpty(gVar.f312736a)) {
            m2.e("MicroMsg.ShareCardMsgMgr", "card id == null", null);
        }
        m2.j("MicroMsg.ShareCardMsgMgr", "sharecard doSyncNetScene card id is " + gVar.f312736a, null);
        t0.Ra().a();
        um1.a0.K();
    }
}
