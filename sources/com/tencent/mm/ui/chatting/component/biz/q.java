package com.tencent.mm.ui.chatting.component.biz;

import com.tencent.mm.autogen.mmdata.rpt.ServiceAcctMuteOpStruct;
import com.tencent.mm.storage.p3;
import java.util.List;
import nt0.b2;
import nt0.kc;

/* loaded from: classes7.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f187121d;

    public q(r rVar, List list) {
        this.f187121d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jG1 = 0;
        int i16 = 0;
        while (true) {
            List list = this.f187121d;
            if (i16 >= list.size()) {
                ServiceAcctMuteOpStruct serviceAcctMuteOpStruct = new ServiceAcctMuteOpStruct();
                serviceAcctMuteOpStruct.f57313d = 1L;
                serviceAcctMuteOpStruct.f57314e = kc.a();
                serviceAcctMuteOpStruct.f57315f = jG1;
                serviceAcctMuteOpStruct.k();
                return;
            }
            p3 p3Var = (p3) list.get(i16);
            if (p3Var != null && !b2.d(p3Var.l1()) && !b2.O(p3Var.l1())) {
                jG1 += p3Var.g1();
            }
            i16++;
        }
    }
}
