package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.oh5;
import wq4.px5;
import wq4.sx5;
import wq4.tx5;

/* loaded from: classes4.dex */
public class e3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f154384d;

    /* renamed from: e */
    public final int f154385e;

    /* renamed from: f */
    public com.tencent.mm.modelbase.u0 f154386f;

    public e3(int i16, long j16, String str, int i17, List list, int i18) {
        list.size();
        this.f154385e = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new sx5();
        lVar.f66575b = new tx5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnstagmemberoption";
        lVar.f66577d = 291;
        lVar.f66578e = 115;
        lVar.f66579f = 1000000115;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154384d = oVarA;
        sx5 sx5Var = (sx5) oVarA.f66620a.f66594a;
        sx5Var.f410264d = i16;
        sx5Var.f410265e = j16;
        sx5Var.f410266f = str;
        sx5Var.f410267g = i17;
        sx5Var.f410269i = i18;
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = str2;
            oh5Var.f406578e = true;
            linkedList.add(oh5Var);
        }
        sx5Var.f410268h = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagMemberOption");
        this.f154386f = u0Var;
        int iDispatch = dispatch(sVar, this.f154384d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagMemberOption");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagMemberOption");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagMemberOption");
        return 291;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagMemberOption");
        if (i17 != 0 || i18 != 0) {
            this.f154386f.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagMemberOption");
            return;
        }
        px5 px5Var = ((tx5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f411144d;
        px5Var.toString();
        com.tencent.mm.plugin.sns.storage.l2 l2VarO0 = l4.Mc().O0(px5Var.f407745d);
        l2VarO0.field_tagId = px5Var.f407745d;
        String str2 = px5Var.f407746e;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        l2VarO0.field_tagName = str2;
        int i19 = this.f154385e;
        if (i19 == 1 || i19 == 2 || i19 == 3) {
            l2VarO0.field_count = px5Var.f407747f;
            l2VarO0.y0(px5Var.f407748g);
        }
        l4.Mc().g1(l2VarO0);
        this.f154386f.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagMemberOption");
    }
}
