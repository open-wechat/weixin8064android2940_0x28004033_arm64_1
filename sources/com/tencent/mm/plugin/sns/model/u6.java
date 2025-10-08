package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.xe;

/* loaded from: classes4.dex */
public class u6 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f154947d;

    public u6(b7 b7Var) {
        this.f154947d = b7Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$1");
        if (n1Var.getType() == 5987) {
            rg0.j1.n().f345592b.s(5987, this);
            if (((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).Ca()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUnreadTipManager", "onBatchObjectDetailSceneEnd: use improveUI, skip", null);
                SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$1");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("getResp", "com.tencent.mm.plugin.sns.model.NetSceneSnsBatchObjectDetail");
            xe xeVar = ((l2) n1Var).f154622f;
            SnsMethodCalculate.markEndTimeMs("getResp", "com.tencent.mm.plugin.sns.model.NetSceneSnsBatchObjectDetail");
            StringBuilder sb6 = new StringBuilder();
            LinkedList linkedList = new LinkedList();
            SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
            b7 b7Var = this.f154947d;
            b7Var.H = linkedList;
            SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
            if (xeVar != null) {
                LinkedList linkedList2 = xeVar.f414235d;
                if (!x8.L0(linkedList2)) {
                    LinkedList linkedList3 = new LinkedList();
                    Iterator it = linkedList2.iterator();
                    while (it.hasNext()) {
                        SnsObject snsObject = (SnsObject) it.next();
                        sb6.append(snsObject.Username);
                        sb6.append(",");
                        if (!b7.a(b7Var).contains(snsObject.Username)) {
                            sb6.append("**,");
                            b7.a(b7Var).add(snsObject.Username);
                            linkedList3.add(Long.valueOf(snsObject.Id));
                            if (b7.a(b7Var).size() >= 3) {
                                break;
                            }
                        }
                    }
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                    jx3.u uVar = b7Var.D;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                    if (uVar != null) {
                        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                        jx3.u uVar2 = b7Var.D;
                        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                        uVar2.f284571o = linkedList3;
                        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                        jx3.u uVar3 = b7Var.D;
                        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                        uVar3.f284570n = b7.a(b7Var);
                    }
                }
            }
            if (!x8.L0(b7.a(b7Var))) {
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                a7 a7Var = b7.f154292J;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                if (a7Var != null) {
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                    a7 a7Var2 = b7.f154292J;
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                    a7Var2.a(b7.a(b7Var));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUnreadTipManager", "onBatchObjectDetailSceneEnd getAvatar, avatar:%s, size:%s", sb6.toString(), Integer.valueOf(b7.a(b7Var).size()));
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$1");
    }
}
