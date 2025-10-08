package com.tencent.mm.plugin.choosemsgfile.ui;

import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class b0 extends m4 {

    /* renamed from: v */
    public String f90233v;

    /* renamed from: w */
    public int f90234w;

    public b0(wh1.w wVar) {
        super(wVar);
        this.f90233v = "";
        this.f90234w = 0;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        m2.j("MicroMsg.FilesFloatBall.ChooseMsgFilesPageFloatBallHelper", "onReceivedBallInfoRemovedEvent, filePath:%s", this.f90233v);
        q2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        m2.j("MicroMsg.FilesFloatBall.ChooseMsgFilesPageFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent, filePath:%s", this.f90233v);
        this.f87783u = false;
        wh1.w wVar = this.f87776n;
        if (wVar == null || wVar.getActivity() == null) {
            return;
        }
        wVar.getActivity().finish();
    }
}
