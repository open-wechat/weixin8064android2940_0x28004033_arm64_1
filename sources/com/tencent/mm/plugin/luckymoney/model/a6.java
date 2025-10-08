package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class a6 extends p5 {
    public a6(String str, String str2, int i16, String str3) {
        HashMap map = new HashMap();
        map.put(gl.d4.COL_USERNAME, str);
        map.put("sendId", str2);
        map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, i16 + "");
        map.put("ver", str3);
        map.put("sendUserName", nt0.w1.s());
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/sharewxhb";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1668;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
