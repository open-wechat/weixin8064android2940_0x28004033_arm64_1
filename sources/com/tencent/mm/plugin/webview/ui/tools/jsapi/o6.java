package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;

/* loaded from: classes13.dex */
public class o6 implements com.tencent.mm.modelbase.y0 {

    /* renamed from: d */
    public final /* synthetic */ p6 f175204d;

    public o6(p6 p6Var) {
        this.f175204d = p6Var;
    }

    @Override // com.tencent.mm.modelbase.y0
    public void a() {
        p6 p6Var = this.f175204d;
        try {
            Bundle bundle = new Bundle();
            bundle.putString("playResult", "onVoicePlayEnd:fail");
            bundle.putString(gl.d4.COL_LOCALID, p6Var.f175213e);
            p6Var.f175214f.f175455x.callback(2002, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "notify voice play end failed : %s", e16.getMessage());
        }
    }
}
