package com.tencent.mm.plugin.lite.storage;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;

/* loaded from: classes12.dex */
public class k extends d {
    public static final e0 L = d.initAutoDBInfo(k.class);

    @Override // com.tencent.mm.plugin.lite.storage.d, ht4.f0
    public e0 getDBInfo() {
        return null;
    }

    public WxaLiteAppInfo y0() {
        WxaLiteAppInfo wxaLiteAppInfo = new WxaLiteAppInfo();
        wxaLiteAppInfo.appId = this.field_appId;
        wxaLiteAppInfo.path = this.field_pkgPath;
        wxaLiteAppInfo.signatureKey = this.field_signatureKey;
        wxaLiteAppInfo.updateTime = this.field_updateTime;
        wxaLiteAppInfo.patchId = this.field_patchId;
        wxaLiteAppInfo.url = this.field_url;
        wxaLiteAppInfo.f27545md5 = this.field_md5;
        wxaLiteAppInfo.lastUseTime = this.field_lastUseTime;
        wxaLiteAppInfo.groupId = this.field_groupId;
        wxaLiteAppInfo.type = this.field_pkgType;
        wxaLiteAppInfo.iLinkVersion = this.field_iLinkVersion;
        wxaLiteAppInfo.version = this.field_version;
        String str = this.field_openOption;
        if (str != null && !str.isEmpty()) {
            try {
                wxaLiteAppInfo.openOption = new lf0.g(this.field_openOption);
            } catch (lf0.f e16) {
                m2.e("MicroMsg.LiteAppInfo", "json parse error: ", e16.toString());
            }
        }
        return wxaLiteAppInfo;
    }
}
