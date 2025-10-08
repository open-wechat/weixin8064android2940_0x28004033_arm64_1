package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.autogen.mmdata.rpt.TeenModeBindStruct;

/* loaded from: classes7.dex */
public final class f1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f163087a;

    /* renamed from: b */
    public final /* synthetic */ BindGuardianUI f163088b;

    public f1(com.tencent.mm.ui.widget.dialog.r3 r3Var, BindGuardianUI bindGuardianUI) {
        this.f163087a = r3Var;
        this.f163088b = bindGuardianUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f163087a.dismiss();
        int i16 = fVar.f66521b;
        BindGuardianUI bindGuardianUI = this.f163088b;
        if (i16 == 0 && fVar.f66520a == 0) {
            com.tencent.mm.storage.d3 d3Var = bindGuardianUI.f162931h;
            kotlin.jvm.internal.o.d(d3Var);
            com.tencent.mm.storage.d3 d3VarJ = nt0.b2.j(d3Var.h1());
            int type = d3VarJ.getType();
            ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
            d3VarJ.setType(type & (-1073741825));
            nt0.b2.f0(d3VarJ);
            TeenModeBindStruct teenModeBindStruct = new TeenModeBindStruct();
            teenModeBindStruct.f58156d = 2L;
            teenModeBindStruct.f58157e = 1L;
            teenModeBindStruct.f58158f = 1L;
            com.tencent.mm.storage.d3 d3Var2 = bindGuardianUI.f162931h;
            kotlin.jvm.internal.o.d(d3Var2);
            teenModeBindStruct.f58159g = teenModeBindStruct.b("targetUsername", d3Var2.h1(), true);
            teenModeBindStruct.k();
            ah0.v.T(200L, e1.f163075d);
        } else {
            BindGuardianUI.K6(bindGuardianUI, fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
