package com.tencent.mm.plugin.lite;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/LiteAppTaskPreloadReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class LiteAppTaskPreloadReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            m2.e("MicroMsg.WxaLiteAppTaskPreloadReceiver", "onReceive NULL intent.", null);
            return;
        }
        w.initLib();
        o oVar = p.f135520a;
        oVar.b(6, new WxaLiteAppStartReport());
        if (intent.hasExtra("task") && intent.hasExtra("appId") && kotlin.jvm.internal.o.b(intent.getStringExtra("task"), "prelogin")) {
            String stringExtra = intent.getStringExtra("appId");
            WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(stringExtra, null);
            if (wxaLiteAppInfoX == null) {
                m2.s("MicroMsg.WxaLiteAppTaskPreloadReceiver", stringExtra.concat(" is not existed"), null);
            } else {
                vz2.i.INSTANCE.a(LiteAppCenter.getAuthUrl(wxaLiteAppInfoX.path, wxaLiteAppInfoX.appId, wxaLiteAppInfoX.signatureKey, false), true, 0, new t(wxaLiteAppInfoX));
            }
        }
        if (intent.hasExtra("task") && kotlin.jvm.internal.o.b(intent.getStringExtra("task"), "updateBaseLibPath")) {
            m2.j("MicroMsg.WxaLiteAppTaskPreloadReceiver", "receive set baselib path", null);
            oVar.d();
        }
    }
}
