package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class y8 implements j11.v0 {
    @Override // j11.v0
    public void a(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.prerenderMiniProgram", "prerender mini pro fail,errCode:" + i16 + ",errMsg:" + str, null);
    }

    @Override // j11.v0
    public void onSuccess() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.prerenderMiniProgram", "prerender mini pro success!", null);
    }
}
