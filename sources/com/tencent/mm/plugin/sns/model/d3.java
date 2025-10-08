package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.oh5;
import wq4.px5;
import wq4.qx5;
import wq4.rx5;

/* loaded from: classes4.dex */
public class d3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f154353d;

    /* renamed from: e */
    public final int f154354e;

    /* renamed from: f */
    public final String f154355f;

    /* renamed from: g */
    public com.tencent.mm.modelbase.u0 f154356g;

    /* renamed from: h */
    public LinkedList f154357h = null;

    /* renamed from: i */
    public int f154358i;

    public d3(int i16) {
        this.f154354e = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qx5();
        lVar.f66575b = new rx5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnstaglist";
        lVar.f66577d = 292;
        lVar.f66578e = 116;
        lVar.f66579f = 1000000116;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154353d = oVarA;
        String str = l4.hc().R0("@__weixintsnstag").field_md5;
        str = str == null ? "" : str;
        this.f154355f = str;
        qx5 qx5Var = (qx5) oVarA.f66620a.f66594a;
        qx5Var.f408573d = i16;
        qx5Var.f408574e = str;
    }

    public List K(long j16) {
        SnsMethodCalculate.markStartTimeMs("getTagList", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = this.f154357h;
        if (linkedList2 == null) {
            SnsMethodCalculate.markEndTimeMs("getTagList", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
            return linkedList;
        }
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            px5 px5Var = (px5) it.next();
            if (px5Var.f407745d == j16) {
                Iterator it5 = px5Var.f407748g.iterator();
                while (it5.hasNext()) {
                    linkedList.add(((oh5) it5.next()).f406577d);
                }
                SnsMethodCalculate.markEndTimeMs("getTagList", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
                return linkedList;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getTagList", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
        return linkedList;
    }

    public com.tencent.mm.plugin.sns.storage.l2 L(com.tencent.mm.plugin.sns.storage.l2 l2Var, px5 px5Var) {
        SnsMethodCalculate.markStartTimeMs("tagToInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
        l2Var.field_tagId = px5Var.f407745d;
        String str = px5Var.f407746e;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        l2Var.field_tagName = str;
        l2Var.field_count = px5Var.f407747f;
        l2Var.y0(px5Var.f407748g);
        SnsMethodCalculate.markEndTimeMs("tagToInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
        return l2Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
        this.f154356g = u0Var;
        int iDispatch = dispatch(sVar, this.f154353d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
        return 292;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        boolean z16;
        Iterator it;
        boolean z17;
        boolean z18;
        boolean z19;
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
        if (i17 != 0 || i18 != 0) {
            this.f154356g.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
            return;
        }
        rx5 rx5Var = (rx5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f154358i = rx5Var.f409387h;
        LinkedList linkedList = rx5Var.f409386g;
        this.f154357h = linkedList;
        String str2 = rx5Var.f409384e;
        if (this.f154355f.equals(str2)) {
            this.f154356g.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
            return;
        }
        List listG0 = l4.Mc().G0();
        if (this.f154354e != 3) {
            Iterator it5 = ((ArrayList) listG0).iterator();
            while (it5.hasNext()) {
                Long l16 = (Long) it5.next();
                Iterator it6 = linkedList.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        z19 = false;
                        break;
                    }
                    if (l16.longValue() == ((px5) it6.next()).f407745d) {
                        z19 = true;
                        break;
                    }
                }
                if (!z19) {
                    it5.remove();
                    l4.Mc().x0(l16.longValue());
                }
            }
        }
        Iterator it7 = linkedList.iterator();
        while (it7.hasNext()) {
            px5 px5Var = (px5) it7.next();
            Long lValueOf = Long.valueOf(px5Var.f407745d);
            SnsMethodCalculate.markStartTimeMs("isListContainId", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
            Iterator it8 = ((ArrayList) listG0).iterator();
            while (true) {
                if (!it8.hasNext()) {
                    SnsMethodCalculate.markEndTimeMs("isListContainId", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
                    z16 = false;
                    break;
                } else if (((Long) it8.next()).longValue() == lValueOf.longValue()) {
                    SnsMethodCalculate.markEndTimeMs("isListContainId", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
                    z16 = true;
                    break;
                }
            }
            if (z16) {
                com.tencent.mm.plugin.sns.storage.l2 l2VarO0 = l4.Mc().O0(px5Var.f407745d);
                String str3 = l2VarO0.field_tagName;
                if ((str3 == null || str3.equals(px5Var.f407746e)) && l2VarO0.field_count == px5Var.f407747f) {
                    SnsMethodCalculate.markStartTimeMs("isMemberListChange", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
                    String[] strArrSplit = l2VarO0.field_memberList.split(",");
                    Iterator it9 = px5Var.f407748g.iterator();
                    while (true) {
                        if (!it9.hasNext()) {
                            it = it7;
                            z17 = false;
                            break;
                        }
                        oh5 oh5Var = (oh5) it9.next();
                        it = it7;
                        int i19 = 0;
                        while (true) {
                            if (i19 >= strArrSplit.length) {
                                z18 = false;
                                break;
                            } else {
                                if (strArrSplit[i19].equals(oh5Var)) {
                                    z18 = true;
                                    break;
                                }
                                i19++;
                            }
                        }
                        if (!z18) {
                            z17 = true;
                            break;
                        }
                        it7 = it;
                    }
                    SnsMethodCalculate.markEndTimeMs("isMemberListChange", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
                    if (z17) {
                    }
                } else {
                    it = it7;
                }
                L(l2VarO0, px5Var);
                l4.Mc().g1(l2VarO0);
            } else {
                com.tencent.mm.plugin.sns.storage.l2 l2Var = new com.tencent.mm.plugin.sns.storage.l2();
                L(l2Var, px5Var);
                l4.Mc().g1(l2Var);
                it = it7;
            }
            it7 = it;
        }
        com.tencent.mm.plugin.sns.storage.y1 y1VarR0 = l4.hc().R0("@__weixintsnstag");
        y1VarR0.field_md5 = str2;
        l4.hc().J1(y1VarR0);
        this.f154356g.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
    }
}
