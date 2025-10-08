package com.tencent.mm.plugin.sns.model;

import android.os.Message;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import tq4.ci;
import wq4.b20;
import wq4.nx5;
import wq4.ox5;

/* loaded from: classes4.dex */
public class a3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b3 f154262a;

    public a3(b3 b3Var) {
        this.f154262a = b3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$RespHandler$1");
        rg0.j1.i();
        if (!rg0.j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$RespHandler$1");
            return;
        }
        b3 b3Var = this.f154262a;
        LinkedList linkedList = b3Var.f154280a;
        if (linkedList != null && !linkedList.isEmpty()) {
            b20 b20Var = (b20) b3Var.f154280a.getFirst();
            int i16 = b20Var.f395256d;
            b3Var.f154280a.removeFirst();
            int i17 = b20Var.f395256d;
            if (i17 == 45) {
                l4.xd().post(new y2(this, b20Var));
            } else if (i17 != 46) {
                b3Var.f154281b.sendEmptyMessage(0);
            } else {
                l4.xd().post(new z2(this, b20Var));
            }
            SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$RespHandler$1");
            return;
        }
        c3 c3Var = b3Var.f154282c;
        c3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("processEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        com.tencent.mm.modelbase.o oVar = c3Var.f154330e;
        ox5 ox5Var = (ox5) oVar.f66621b.f66604a;
        nx5 nx5Var = (nx5) oVar.f66620a.f66594a;
        byte[] bArrC = ci.c(nx5Var.f406108e.f405660f.g(), ox5Var.f406874f.f405660f.g());
        if (bArrC != null && bArrC.length > 0) {
            dv0.e2.f216291a.d(bArrC, true);
        }
        nx5Var.f406108e.d(bArrC);
        if ((nx5Var.f406107d & ox5Var.f406873e) == 0) {
            c3Var.f154331f.onSceneEnd(0, 0, "", c3Var);
            SnsMethodCalculate.markEndTimeMs("processEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        } else {
            c3Var.doScene(c3Var.dispatcher(), c3Var.f154331f);
            SnsMethodCalculate.markEndTimeMs("processEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$RespHandler$1");
    }
}
