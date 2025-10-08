package com.tencent.mm.plugin.scanner.model;

/* loaded from: classes13.dex */
public abstract class i {
    public static final void a(int i16, h hVar) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[11];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = 0;
        objArr[2] = Integer.valueOf(hVar != null ? hVar.f149549a : 0);
        objArr[3] = Integer.valueOf(hVar != null ? hVar.f149550b : 0);
        objArr[4] = Integer.valueOf(hVar != null ? hVar.f149551c : 0);
        objArr[5] = Integer.valueOf(hVar != null ? hVar.f149552d : 0);
        objArr[6] = Integer.valueOf(hVar != null ? hVar.f149553e : 0);
        objArr[7] = Integer.valueOf(hVar != null ? hVar.f149554f : 0);
        objArr[8] = Integer.valueOf(hVar != null ? hVar.f149555g : 0);
        objArr[9] = Integer.valueOf(hVar != null ? hVar.f149556h : 0);
        objArr[10] = "";
        g0Var.c(24657, objArr);
    }
}
