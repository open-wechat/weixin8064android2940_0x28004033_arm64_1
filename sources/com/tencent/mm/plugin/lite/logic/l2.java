package com.tencent.mm.plugin.lite.logic;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.mm.plugin.lite.LiteAppTaskPreloadReceiver;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public class l2 implements com.tencent.mm.plugin.lite.api.f {
    public l2(m2 m2Var) {
    }

    @Override // com.tencent.mm.plugin.lite.api.f
    public void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppNewXmlConsumer", "update liteapp baselib fail.", null);
    }

    @Override // com.tencent.mm.plugin.lite.api.f
    public void b(WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo, int i16) {
        Intent intent = new Intent();
        intent.setClass(a3.f181960a, LiteAppTaskPreloadReceiver.class);
        intent.addFlags(268435456);
        intent.putExtra("task", "updateBaseLibPath");
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_PATH, wxaLiteAppBaselibInfo.path);
        a3.f181960a.sendBroadcast(intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppNewXmlConsumer", "update liteapp baselib success.", null);
    }
}
