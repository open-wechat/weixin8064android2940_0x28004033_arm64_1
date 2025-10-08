package com.tencent.mm.plugin.scanner;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import w80.x1;
import wq4.ig3;
import wq4.ye;
import wq4.ze;

/* loaded from: classes6.dex */
public class w implements a65.a {
    public w(x xVar) {
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.b bVar = (h65.b) obj;
        e65.b bVarC = e65.u.c();
        int iIntValue = ((Integer) bVar.a(0)).intValue();
        x1 x1Var = (x1) bVar.a(1);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ye();
        lVar.f66575b = new ze();
        String str = x1Var.f389783a;
        int i16 = y0.d(iIntValue, str) ? 3 : y0.o(iIntValue, str) ? 4 : y0.h(iIntValue, str) ? 2 : y0.l(iIntValue, str) ? 1 : y0.n(iIntValue, str) ? 7 : y0.m(iIntValue, str) ? 5 : y0.k(iIntValue, str) ? 6 : y0.g(iIntValue, str) ? 9 : -1;
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_wxpay_pay_batchgeturlinfo, false)) {
            m2.j("MicroMsg.FetchQRCodeInfoService", "no abtest, fetchQRCodeInfo url:batchgeturlinfo", null);
            lVar.f66576c = "/cgi-bin/micromsg-bin/batchgeturlinfo";
            lVar.f66577d = 3964;
        } else if (i16 == 5 || i16 == 6) {
            m2.j("MicroMsg.FetchQRCodeInfoService", "fetchQRCodeInfo url:pay-batchgeturlinfo", null);
            lVar.f66576c = "/cgi-bin/mmpay-bin/pay-batchgeturlinfo";
            lVar.f66577d = 14949;
            lVar.f66588o = 2;
        } else {
            m2.j("MicroMsg.FetchQRCodeInfoService", "fetchQRCodeInfo url:batchgeturlinfo", null);
            lVar.f66576c = "/cgi-bin/micromsg-bin/batchgeturlinfo";
            lVar.f66577d = 3964;
        }
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ye yeVar = (ye) oVarA.f66620a.f66594a;
        ig3 ig3Var = new ig3();
        ig3Var.f401565d = x1Var.f389783a;
        ig3Var.f401566e = i16;
        ig3Var.f401567f = x1Var.f389784b;
        ig3Var.f401568g = x1Var.f389785c;
        ig3Var.f401569h = x1Var.f389786d;
        ig3Var.f401570i = x1Var.f389787e;
        yeVar.f415126f = 1;
        LinkedList linkedList = new LinkedList();
        linkedList.add(ig3Var);
        yeVar.f415124d = linkedList.size();
        yeVar.f415125e = linkedList;
        com.tencent.mm.ipcinvoker.wx_extension.h0.a(oVarA, new v(this, bVarC));
        return null;
    }
}
