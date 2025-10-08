package com.tencent.mm.plugin.offline;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes10.dex */
public class o implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f143675d;

    public o(q qVar) {
        this.f143675d = qVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if ((n1Var instanceof nd3.e) && i16 == 0 && i17 == 0) {
            nd3.e eVar = (nd3.e) n1Var;
            int i18 = eVar.f310281e;
            q.f143678d = i18;
            if (i18 == 0) {
                q.f143678d = 5000;
            }
            m2.j("MicroMsg.OfflineGetMsgLogic", "NetSceneOfflineGetMsg: ackkey: %s, appMsg: %s", eVar.f310282f, eVar.f310280d);
            if (x8.K0(eVar.f310280d) || x8.K0(eVar.f310282f)) {
                m2.j("MicroMsg.OfflineGetMsgLogic", "OfflineGetMsgLogic msg is null", null);
            } else if (q.d(eVar.f310282f, eVar.f310280d)) {
                m2.j("MicroMsg.OfflineGetMsgLogic", "from cgi", null);
                if (da.c(eVar.f310280d, "sysmsg", null) == null) {
                    return;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(135L, 71L, 1L, true);
                nd3.c0 c0VarSa = c0.da().sa();
                String str2 = eVar.f310280d;
                c0VarSa.getClass();
                m2.j("MicroMsg.WalletOfflineMsgManager", "notifyMsgFromCgi", null);
                if (!TextUtils.isEmpty(str2)) {
                    Map mapC = da.c(str2, "sysmsg", null);
                    int iO = -1;
                    if (mapC != null) {
                        iO = x8.O((String) mapC.get(".sysmsg.paymsg.PayMsgType"), -1);
                    }
                    if (iO != 7 && iO != 10) {
                        m2.j("MicroMsg.WalletOfflineMsgManager", "process msg from pull", null);
                        c0VarSa.h(str2);
                        c0VarSa.a(str2, false);
                    }
                }
            }
            m2.j("MicroMsg.OfflineGetMsgLogic", "mIntercal=" + q.f143678d, null);
            e4 e4Var = this.f143675d.f143680b;
            long j16 = (long) q.f143678d;
            e4Var.c(j16, j16);
        }
    }
}
