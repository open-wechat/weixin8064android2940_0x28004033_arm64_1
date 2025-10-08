package com.tencent.mm.ui.tools;

import com.tencent.mm.autogen.events.MiniQbFloatBallMenuActionEvent;
import dl.tj;

/* loaded from: classes6.dex */
public class MiniQbCallBackUI extends MiniQbCallBackBaseUI {
    @Override // com.tencent.mm.ui.tools.MiniQbCallBackBaseUI
    public void K6(String str, String str2, int i16, String str3, int i17) {
        super.K6(str, str2, i16, str3, i17);
        MiniQbFloatBallMenuActionEvent miniQbFloatBallMenuActionEvent = new MiniQbFloatBallMenuActionEvent();
        tj tjVar = miniQbFloatBallMenuActionEvent.f51842g;
        tjVar.f214162a = i16;
        tjVar.f214163b = str3;
        tjVar.f214164c = i17;
        miniQbFloatBallMenuActionEvent.e();
    }

    @Override // com.tencent.mm.ui.tools.MiniQbCallBackBaseUI
    public String L6() {
        return "MicroMsg.FilesFloatBall.MiniQbCallBackUI";
    }
}
