package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class r5 extends p5 {

    /* renamed from: h, reason: collision with root package name */
    public final String f136858h;

    /* renamed from: i, reason: collision with root package name */
    public final String f136859i;

    public r5(String str, String str2, String str3, String str4) {
        this.f136858h = str3;
        this.f136859i = str2;
        HashMap map = new HashMap();
        map.put("sendId", str);
        map.put("receiveId", str3);
        boolean z16 = x8.f182599a;
        map.put("wishing", URLEncoder.encode(str2 == null ? "" : str2));
        map.put("ver", str4);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/wishwxhb";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1682;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
