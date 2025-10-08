package com.tencent.mm.plugin.brandservice.ui.timeline;

import java.util.List;

/* loaded from: classes7.dex */
public class m3 implements com.tencent.mm.storage.f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k3 f88781a;

    public m3(k3 k3Var) {
        this.f88781a = k3Var;
    }

    @Override // com.tencent.mm.storage.f1
    public void a(Object obj, com.tencent.mm.storage.d1 d1Var) {
        com.tencent.mm.storage.y0 y0Var;
        k3 k3Var = this.f88781a;
        if (d1Var != null) {
            com.tencent.mm.storage.e1 e1Var = d1Var.f183308a;
            if (e1Var == com.tencent.mm.storage.e1.INSERT && (y0Var = d1Var.f183309b) != null) {
                k3Var.f88742e.add(0, y0Var);
            } else if (e1Var == com.tencent.mm.storage.e1.DELETE) {
                List list = k3Var.f88742e;
                com.tencent.mm.storage.y0 y0Var2 = list.size() > 0 ? (com.tencent.mm.storage.y0) list.get(list.size() - 1) : null;
                if (y0Var2 != null) {
                    List list2 = k3Var.f88742e;
                    list2.clear();
                    com.tencent.mm.storage.n1 n1VarSa = bu0.x2.Sa();
                    long j16 = y0Var2.field_createTime;
                    list2.addAll(n1VarSa.R0(n1VarSa.f183627d.l("BizTimeLineSingleMsgInfo", null, "createTime>=?", new String[]{"" + j16}, null, null, "createTime DESC")));
                }
            }
        }
        k3Var.notifyDataSetChanged();
    }
}
