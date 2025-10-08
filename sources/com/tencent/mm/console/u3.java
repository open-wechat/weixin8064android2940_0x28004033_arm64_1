package com.tencent.mm.console;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes7.dex */
public class u3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        String stringExtra = intent.getStringExtra("type");
        if (stringExtra != null) {
            int iHashCode = stringExtra.hashCode();
            if (iHashCode != 740154499) {
                if (iHashCode == 951526432 && stringExtra.equals("contact")) {
                    String stringExtra2 = intent.getStringExtra(gl.d4.COL_USERNAME);
                    if (((stringExtra2 == null || wk5.n0.K(stringExtra2)) ? 1 : 0) == 0) {
                        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(stringExtra2, true);
                        kotlin.jvm.internal.o.d(d3VarN);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "print contact:%s", "name:" + d3VarN.h1() + " type:" + d3VarN.getType() + " uiType:" + d3VarN.g1() + " isTypeInConvBox:" + d3VarN.C2() + " isUITypeInConvBox:" + d3VarN.D2() + " isPlaceTop:" + d3VarN.z2() + " uin:" + d3VarN.L + " alias:" + d3VarN.y0() + " conRemark:" + d3VarN.F0() + " nickname:" + d3VarN.S0() + " conRemarkPYFull:" + d3VarN.G0() + " quanPin:" + d3VarN.Z0() + " verifyFlag:" + d3VarN.l1() + " bizType:" + d3VarN.f248408q1 + " usernameFlag:" + d3VarN.i1() + " showHead:" + d3VarN.c1() + " antiSpamTicket:" + d3VarN.f248426y1);
                        return;
                    }
                    return;
                }
                return;
            }
            if (stringExtra.equals("conversation")) {
                String stringExtra3 = intent.getStringExtra(gl.d4.COL_USERNAME);
                if (stringExtra3 == null || wk5.n0.K(stringExtra3)) {
                    return;
                }
                com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(stringExtra3);
                kotlin.jvm.internal.o.d(p3VarP);
                Object[] objArr = {"name:" + p3VarP.l1() + " parentRef:" + p3VarP.Z0() + " msgCount:" + p3VarP.W0() + " unReadCount:" + p3VarP.g1() + " chatmode:" + p3VarP.E0() + " status:" + p3VarP.e1() + " isSend:" + p3VarP.S0() + " conversationTime:" + p3VarP.F0() + " msgType:" + p3VarP.Y0() + " flag:" + p3VarP.O0() + ' '};
                Locale locale = Locale.CHINA;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, 1);
                String str = String.format(locale, "print conversation:%s", Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                kotlin.jvm.internal.o.f(str, "format(...)");
                if (str.length() <= 3000) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", str, null);
                    return;
                }
                Iterator it = ((ArrayList) wk5.p0.t0(str, 3000)).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i16 = i + 1;
                    if (i < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "LongLogSub:" + i + " -- " + ((String) next), null);
                    i = i16;
                }
            }
        }
    }
}
