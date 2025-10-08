package com.tencent.mm.plugin.wepkg.model;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.config.LiteAppConfigMgr;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.sdk.platformtools.m2;
import yy0.o1;

/* loaded from: classes6.dex */
public abstract class j {
    public static void a(k kVar) {
        String str;
        if (o1.W) {
            m2.j("MicroMsg.GameCenterLiteAppManager", "updateLiteAppInfo, but ignoreGameLiteCheck, patchId: ", kVar.f178217c);
            return;
        }
        WxaLiteAppInfo wxaLiteAppInfoZb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zb(kVar.f178215a);
        if (wxaLiteAppInfoZb != null && (str = wxaLiteAppInfoZb.patchId) != null && str.equals(kVar.f178217c)) {
            m2.j("MicroMsg.GameCenterLiteAppManager", "updateLiteAppInfo, patchId is same : ", kVar.f178217c);
        }
        WxaLiteAppInfo wxaLiteAppInfo = new WxaLiteAppInfo();
        wxaLiteAppInfo.appId = kVar.f178215a;
        wxaLiteAppInfo.patchId = kVar.f178217c;
        wxaLiteAppInfo.path = kVar.f178218d;
        wxaLiteAppInfo.signatureKey = kVar.f178216b;
        wxaLiteAppInfo.type = "release";
        wxaLiteAppInfo.updateTime = System.currentTimeMillis() / 1000;
        wxaLiteAppInfo.groupId = "game";
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        try {
            z0.r().T(wxaLiteAppInfo);
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppFeatureService", e16, "", new Object[0]);
        }
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        String str2 = wxaLiteAppInfo.appId;
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        try {
            LiteAppConfigMgr.getInstance().mergeConfig(str2);
        } catch (Exception e17) {
            m2.n("MicroMsg.LiteAppFeatureService", e17, "", new Object[0]);
        }
    }
}
