package l13;

import android.net.Uri;
import bv4.n0;
import com.tencent.mm.autogen.events.WalletReceiveLuckyMoneyAppMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.b20;
import nt0.w1;
import pb0.a3;
import rd5.t0;
import rf4.k1;

/* loaded from: classes10.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WalletReceiveLuckyMoneyAppMsgEvent walletReceiveLuckyMoneyAppMsgEvent = (WalletReceiveLuckyMoneyAppMsgEvent) iEvent;
        j13.m mVarMa = j13.m.ma();
        mVarMa.getClass();
        if (!x8.K0(walletReceiveLuckyMoneyAppMsgEvent.f52316g.f212363a)) {
            b20 b20Var = walletReceiveLuckyMoneyAppMsgEvent.f52316g;
            rn0.q qVarU = rn0.q.u(b20Var.f212363a);
            if (!x8.K0(qVarU.f347465p1)) {
                m2.j("MicroMsg.SubCoreLuckyMoney", "receiver\uff1aget new xml from server: %s", qVarU.f347465p1);
                String str = qVarU.f347465p1;
                String queryParameter = "";
                if (str == null) {
                    str = "";
                }
                try {
                    queryParameter = Uri.parse(str).getQueryParameter("sendid");
                } catch (Exception unused) {
                }
                rn0.c cVar = (rn0.c) qVarU.x(rn0.c.class);
                k1 k1VarG0 = ((a3) n0.c(a3.class)).Ba().G0(qVarU.f347465p1);
                if (k1VarG0 == null) {
                    k1VarG0 = new k1();
                }
                if (x8.K0(k1VarG0.field_mNativeUrl)) {
                    k1VarG0.field_mNativeUrl = qVarU.f347465p1;
                    k1VarG0.field_receiveStatus = 0;
                    if (!x8.K0(cVar.f347228n)) {
                        k1VarG0.field_hbType = 3;
                        k1VarG0.field_exclusiveUsername = cVar.f347228n;
                    }
                    k1VarG0.field_invalidtime = qVarU.L0;
                    k1VarG0.field_sender = b20Var.f212364b;
                    k1VarG0.field_sendId = queryParameter;
                    k1VarG0.field_msgSvrId = b20Var.f212365c;
                }
                ((a3) n0.c(a3.class)).Ba().replace(k1VarG0);
                if (k1VarG0.field_hbType == 3 && w1.s().equals(k1VarG0.field_exclusiveUsername)) {
                    String str2 = b20Var.f212364b;
                    ((t0) t0.f344539d).h(new j13.i(mVarMa, str2, true), "update_hb_red_flag_2");
                }
                f23.e eVar = new f23.e();
                eVar.field_send_id = queryParameter;
                if (!mVarMa.sa().get(eVar, new String[0])) {
                    eVar.field_open_count = 0;
                    mVarMa.sa().insert(eVar);
                }
            }
        }
        return false;
    }
}
