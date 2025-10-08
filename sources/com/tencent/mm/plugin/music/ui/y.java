package com.tencent.mm.plugin.music.ui;

import com.tencent.mm.pluginsdk.model.app.t4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class y implements t4 {
    public y(MusicMainUI musicMainUI) {
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        m2.j("MicroMsg.Music.MusicMainUI", "onLaunchApp launchSuccess:%b", Boolean.valueOf(z16));
    }
}
