package dv0;

import com.tencent.mm.modelmulti.WxaInfo;

/* loaded from: classes3.dex */
public final class o2 {
    public o2(kotlin.jvm.internal.i iVar) {
    }

    public final WxaInfo a(un4.v vVar) {
        if (vVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaInfo", "from, msgSrcWxaInfo is null", null);
            return null;
        }
        String appId = vVar.getAppId();
        if (appId == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaInfo", "from, appId is null", null);
            return null;
        }
        String nickname = vVar.getNickname();
        if (nickname == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaInfo", "from, nickname is null", null);
            return null;
        }
        String iconUrl = vVar.getIconUrl();
        if (iconUrl == null) {
            iconUrl = "";
        }
        return new WxaInfo(appId, nickname, iconUrl, vVar.k(), vVar.m(), vVar.o(), vVar.p());
    }

    public final WxaInfo b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        un4.v vVar = new un4.v();
        vVar.fromXml(str);
        return a(vVar);
    }
}
