package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import wq4.uu5;

/* loaded from: classes4.dex */
public class gk implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ hk f158645d;

    public gk(hk hkVar) {
        this.f158645d = hkVar;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$4$2");
        com.tencent.mm.plugin.sns.storage.r1 r1VarQb = com.tencent.mm.plugin.sns.model.l4.Qb();
        hk hkVar = this.f158645d;
        r1VarQb.updateNotify(hkVar.f158703d, false, new String[0]);
        uu5 uu5Var = new uu5();
        try {
            uu5Var.parseFrom(hkVar.f158708i.field_curActionBuf);
            com.tencent.mm.plugin.sns.model.d6.l(hkVar.f158703d, uu5Var.f411966d);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsMsgUI", e16, "bless parse acion error", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$4$2");
    }
}
