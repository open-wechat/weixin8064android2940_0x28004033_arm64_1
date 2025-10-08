package com.tencent.mm.ui.chatting.component;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes7.dex */
public class hh implements nt0.y9 {

    /* renamed from: a */
    public final /* synthetic */ kh f187510a;

    public hh(kh khVar) {
        this.f187510a = khVar;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        String str;
        String str2;
        if (sVar == null) {
            return;
        }
        kh khVar = this.f187510a;
        khVar.getClass();
        String strQ0 = sVar.q0();
        long jU = !com.tencent.mm.sdk.platformtools.x8.K0(strQ0) ? com.tencent.mm.sdk.platformtools.x8.U(strQ0, 0L) : 0L;
        if (jU != 0) {
            str = "TypingTrigger_ISP" + jU;
            str2 = "TypingInterval_ISP" + jU;
        } else {
            str = "TypingTrigger";
            str2 = "TypingInterval";
        }
        boolean zM = rg0.j1.b().m();
        String str3 = PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT;
        String str4 = "15";
        if (zM) {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d(str);
            if (strD != null) {
                str3 = strD;
            }
            String strD2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d(str2);
            if (strD2 != null) {
                str4 = strD2;
            }
        }
        khVar.f187665e = com.tencent.mm.sdk.platformtools.x8.O(str3, 0);
        khVar.f187666f = com.tencent.mm.sdk.platformtools.x8.O(str4, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SignallingComponent", "ispId: %d, trigger:%d, interval:%d", Long.valueOf(jU), Integer.valueOf(khVar.f187665e), Integer.valueOf(khVar.f187666f));
        int i16 = khVar.f187665e;
        if (i16 != -1 && i16 != -2 && i16 <= 0) {
            khVar.f187665e = 10;
        }
        if (khVar.f187666f <= 0) {
            khVar.f187666f = 15;
        }
        sVar.C(khVar.f187666f * 1000, 20000L);
    }
}
