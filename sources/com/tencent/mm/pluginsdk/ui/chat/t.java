package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class t implements de5.h {
    public t(AppPanel appPanel) {
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AppPanel_preMakeConnection";
    }

    @Override // java.lang.Runnable
    public void run() {
        hu0.c3.Ka().getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "preMakeConnection ret:%d", 0);
        AppPanel.f179639p0 = false;
    }
}
