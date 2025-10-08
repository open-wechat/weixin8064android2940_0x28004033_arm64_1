package com.tencent.mm.legacy.app;

import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes8.dex */
public class g0 extends sg0.x {
    public g0(WeChatSplashStartup weChatSplashStartup) {
    }

    @Override // sg0.t
    public void b() {
        m2.j("MicroMsg.WeChatSplashStartup", "VoiceOverUsingReport, onStartupDone", null);
        if (!a3.q()) {
            m2.j("MicroMsg.WeChatSplashStartup", "VoiceOverUsingReport, not mail process.", null);
            return;
        }
        if (!j1.a()) {
            m2.j("MicroMsg.WeChatSplashStartup", "VoiceOverUsingReport, account not ready.", null);
        } else if (!AccUtil.INSTANCE.isAccessibilityEnabled()) {
            m2.j("MicroMsg.WeChatSplashStartup", "VoiceOverUsingReport, voiceover disable.", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29123, 1);
            m2.j("MicroMsg.WeChatSplashStartup", "VoiceOverUsingReport, voiceover enable report.", null);
        }
    }
}
