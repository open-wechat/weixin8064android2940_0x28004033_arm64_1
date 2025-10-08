package com.tencent.mm.plugin.lite.logic;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.LiteAppTaskPreloadReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class r1 implements com.tencent.mm.plugin.lite.api.f {

    /* renamed from: a */
    public final /* synthetic */ z0 f135394a;

    public r1(z0 z0Var) {
        this.f135394a = z0Var;
    }

    @Override // com.tencent.mm.plugin.lite.api.f
    public void a(int i16) throws JSONException {
        z0 z0Var = this.f135394a;
        c2 c2Var = (c2) ((ConcurrentHashMap) z0Var.f135458e).get(LiteAppCenter.LITE_APP_BASE_LIB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteAppBaselib fail.errCode: %d, checkItem: %s.", Integer.valueOf(i16), c2Var);
        if (c2Var == null) {
            return;
        }
        ((ConcurrentHashMap) z0Var.f135458e).remove(LiteAppCenter.LITE_APP_BASE_LIB);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = c2Var.f135297b;
        if (jCurrentTimeMillis - j16 > 10000 || jCurrentTimeMillis - j16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "Download liteapp exception succ errCode=%d start=%d now=%d", Integer.valueOf(i16), Long.valueOf(c2Var.f135297b), Long.valueOf(System.currentTimeMillis()));
        }
        z0 z0Var2 = this.f135394a;
        long j17 = c2Var.f135297b;
        long j18 = c2Var.f135300e;
        long j19 = c2Var.f135301f;
        z0Var2.M(i16, LiteAppCenter.LITE_APP_BASE_LIB, jCurrentTimeMillis - j17, j18 - j17, j19 - j18, jCurrentTimeMillis - j19, 2);
    }

    @Override // com.tencent.mm.plugin.lite.api.f
    public void b(WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo, int i16) {
        z0 z0Var = this.f135394a;
        c2 c2Var = (c2) ((ConcurrentHashMap) z0Var.f135458e).get(LiteAppCenter.LITE_APP_BASE_LIB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteAppBaselib success.info: %s, checkItem: %s.", wxaLiteAppBaselibInfo, c2Var);
        if (c2Var == null) {
            return;
        }
        ((ConcurrentHashMap) z0Var.f135458e).remove(LiteAppCenter.LITE_APP_BASE_LIB);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = c2Var.f135297b;
        if (jCurrentTimeMillis - j16 > 10000 || jCurrentTimeMillis - j16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "Download liteapp exception succ errCode=%d start=%d now=%d", Integer.valueOf(i16), Long.valueOf(c2Var.f135297b), Long.valueOf(System.currentTimeMillis()));
        }
        z0 z0Var2 = this.f135394a;
        long j17 = c2Var.f135297b;
        long j18 = c2Var.f135300e;
        long j19 = c2Var.f135301f;
        z0Var2.M(i16, LiteAppCenter.LITE_APP_BASE_LIB, jCurrentTimeMillis - j17, j18 - j17, j19 - j18, jCurrentTimeMillis - j19, 2);
        if (wxaLiteAppBaselibInfo == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClass(a3.f181960a, LiteAppTaskPreloadReceiver.class);
        intent.addFlags(268435456);
        intent.putExtra("task", "updateBaseLibPath");
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_PATH, wxaLiteAppBaselibInfo.path);
        a3.f181960a.sendBroadcast(intent);
    }
}
