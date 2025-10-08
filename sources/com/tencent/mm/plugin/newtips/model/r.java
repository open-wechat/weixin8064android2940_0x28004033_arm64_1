package com.tencent.mm.plugin.newtips.model;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import nt0.kc;

/* loaded from: classes9.dex */
public class r implements Runnable {
    public r(s sVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.NewTips.NewTipsXMLConsumer", "consumeNewXml() batch delete expire data!!", null);
        nc3.b bVarFa = jc3.i.fa();
        long jA = kc.a() / 1000;
        i0 i0Var = bVarFa.f309910d;
        try {
            i0Var.delete("NewTipsInfo2", "disappearTime!=0 and disappearTime<?", new String[]{jA + ""});
            i0Var.delete("NewTipsInfo2", "disappearTime=0 and exposureTime!=0 and exposureDisappearTime<?", new String[]{jA + ""});
        } catch (Exception e16) {
            m2.e("MicroMsg.NewTips.NewTipsInfoStorage", "deleteExpireData NewTipsInfo by dissappearTime [%s]", e16.toString());
        }
    }
}
