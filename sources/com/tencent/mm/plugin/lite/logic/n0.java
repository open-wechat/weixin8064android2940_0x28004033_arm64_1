package com.tencent.mm.plugin.lite.logic;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.mm.plugin.lite.LiteAppTaskPreloadReceiver;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public class n0 implements com.tencent.mm.plugin.lite.api.f {
    public n0(p0 p0Var) {
    }

    @Override // com.tencent.mm.plugin.lite.api.f
    public void a(int i16) {
        ((rd5.t0) rd5.t0.f344539d).B(new m0(this));
    }

    @Override // com.tencent.mm.plugin.lite.api.f
    public void b(WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo, int i16) {
        Intent intent = new Intent();
        intent.setClass(a3.f181960a, LiteAppTaskPreloadReceiver.class);
        intent.addFlags(268435456);
        intent.putExtra("task", "updateBaseLibPath");
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_PATH, wxaLiteAppBaselibInfo.path);
        a3.f181960a.sendBroadcast(intent);
        ((rd5.t0) rd5.t0.f344539d).B(new l0(this));
    }
}
