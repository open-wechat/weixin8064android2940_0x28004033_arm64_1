package com.tencent.mm.plugin.lite.storage;

import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import ht4.e0;

/* loaded from: classes12.dex */
public class g extends b {
    public static final e0 H = b.initAutoDBInfo(g.class);

    @Override // com.tencent.mm.plugin.lite.storage.b, ht4.f0
    public e0 getDBInfo() {
        return null;
    }

    public WxaLiteAppBaselibInfo y0() {
        WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo = new WxaLiteAppBaselibInfo();
        wxaLiteAppBaselibInfo.majorVersion = this.field_majorVersion;
        wxaLiteAppBaselibInfo.path = this.field_pkgPath;
        wxaLiteAppBaselibInfo.signatureKey = this.field_signatureKey;
        wxaLiteAppBaselibInfo.updateTime = this.field_updateTime;
        wxaLiteAppBaselibInfo.patchId = this.field_patchId;
        wxaLiteAppBaselibInfo.url = this.field_url;
        wxaLiteAppBaselibInfo.f27544md5 = this.field_md5;
        wxaLiteAppBaselibInfo.lastUseTime = this.field_lastUseTime;
        wxaLiteAppBaselibInfo.type = this.field_pkgType;
        wxaLiteAppBaselibInfo.iLinkVersion = this.field_iLinkVersion;
        wxaLiteAppBaselibInfo.version = this.field_version;
        return wxaLiteAppBaselibInfo;
    }
}
