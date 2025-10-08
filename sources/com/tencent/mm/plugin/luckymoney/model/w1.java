package com.tencent.mm.plugin.luckymoney.model;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.em3;
import wq4.le3;

/* loaded from: classes10.dex */
public class w1 implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a */
    public final /* synthetic */ i2 f136947a;

    public w1(i2 i2Var) {
        this.f136947a = i2Var;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) {
        LinkedList linkedList;
        le3 le3Var = (le3) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "do get show source net callback", null);
        if (le3Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "retcode: %s", Integer.valueOf(le3Var.f403999d));
            if (le3Var.f403999d != 0 || (linkedList = le3Var.f404001f) == null) {
                return;
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                em3 em3Var = (em3) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "load resource: %s, %s", em3Var.f398296d, em3Var.f398298f);
                if (em3Var.f398297e <= 0) {
                    this.f136947a.f136695d.Db(em3Var);
                }
            }
        }
    }
}
