package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class l extends de5.b {
    public l(AppPanel appPanel) {
    }

    @Override // de5.g
    public String getKey() {
        return "initAppGrid";
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppPanel", "initAppGrid ANR!", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(999L, 2L, 1L);
    }
}
