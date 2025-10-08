package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class l9 implements com.tencent.mm.ui.qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176204d;

    public l9(com.tencent.mm.ipcinvoker.r rVar) {
        this.f176204d = rVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPublishTextState", "LuggageActivityHelper callback:" + i17, null);
        Bundle bundle = new Bundle();
        bundle.putInt("KEY_RESULT_CODE", i17);
        bundle.putParcelable("KEY_RESULT_DATA", intent.getExtras());
        this.f176204d.a(bundle);
    }
}
