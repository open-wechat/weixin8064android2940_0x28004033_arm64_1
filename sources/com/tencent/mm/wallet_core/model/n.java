package com.tencent.mm.wallet_core.model;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f200591a;

    /* renamed from: b, reason: collision with root package name */
    public final String f200592b;

    public n(String str) {
        this.f200591a = "";
        this.f200592b = "";
        if (x8.K0(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f200591a = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            jSONObject.optString("body1");
            jSONObject.optString("body2");
            this.f200592b = jSONObject.optString("button");
        } catch (Exception e16) {
            m2.e("MicroMsg.CrtRtnWoding", "crtwoding error %s", e16.getMessage());
        }
    }

    public n() {
        this.f200591a = "";
        this.f200592b = "";
    }
}
