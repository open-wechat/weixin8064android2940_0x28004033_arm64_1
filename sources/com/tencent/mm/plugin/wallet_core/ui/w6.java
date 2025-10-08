package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class w6 {

    /* renamed from: a */
    public final String f170730a;

    /* renamed from: b */
    public final String f170731b;

    /* renamed from: c */
    public final String f170732c;

    /* renamed from: d */
    public final String f170733d;

    /* renamed from: e */
    public final String f170734e;

    public w6(WalletOrderInfoOldUI walletOrderInfoOldUI, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("activity_change_info")) == null) {
            return;
        }
        this.f170730a = jSONObjectOptJSONObject.optString("url");
        this.f170731b = jSONObjectOptJSONObject.optString("wording");
        this.f170732c = jSONObjectOptJSONObject.optString("icon");
        this.f170733d = jSONObjectOptJSONObject.optString("btn_text");
        this.f170734e = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
    }

    public String toString() {
        return this.f170730a + " , " + this.f170731b + " , " + this.f170732c + " , " + this.f170733d + " , " + this.f170734e;
    }
}
