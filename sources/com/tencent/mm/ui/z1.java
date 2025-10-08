package com.tencent.mm.ui;

import wq4.nx;

/* loaded from: classes9.dex */
public class z1 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d */
    public final /* synthetic */ CheckCanSubscribeBizUI f199303d;

    public z1(CheckCanSubscribeBizUI checkCanSubscribeBizUI) {
        this.f199303d = checkCanSubscribeBizUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        nx nxVar = (nx) oVar.f66621b.f66604a;
        String str2 = nxVar.f406103d;
        CheckCanSubscribeBizUI checkCanSubscribeBizUI = this.f199303d;
        checkCanSubscribeBizUI.f185026r = str2;
        if (i16 == 0 && i17 == 0 && !com.tencent.mm.sdk.platformtools.x8.K0(str2) && !com.tencent.mm.sdk.platformtools.x8.K0(nxVar.f406104e)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "RunCgi.run callback ok", null);
            checkCanSubscribeBizUI.f185017f = nxVar.f406104e;
            checkCanSubscribeBizUI.f185031w = nxVar.f406105f;
            CheckCanSubscribeBizUI.K6(checkCanSubscribeBizUI);
            return 0;
        }
        if (ic.a(checkCanSubscribeBizUI, i16, i17, str, 7)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CheckCanSubscribeBizUI", "RunCgi.run callback RESULT_CODE_NORMAL_ERROR", null);
            checkCanSubscribeBizUI.setResult(5);
            checkCanSubscribeBizUI.finish();
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CheckCanSubscribeBizUI", "RunCgi.run callback RESULT_CODE_FORBID", null);
        checkCanSubscribeBizUI.L6(i16, i17, str);
        checkCanSubscribeBizUI.setResult(3);
        checkCanSubscribeBizUI.finish();
        return 0;
    }
}
