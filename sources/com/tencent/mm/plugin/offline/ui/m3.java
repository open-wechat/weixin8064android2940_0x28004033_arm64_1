package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class m3 {

    /* renamed from: a, reason: collision with root package name */
    public String f143871a;

    /* renamed from: b, reason: collision with root package name */
    public String f143872b;

    /* renamed from: c, reason: collision with root package name */
    public String f143873c;

    /* renamed from: d, reason: collision with root package name */
    public String f143874d;

    /* renamed from: e, reason: collision with root package name */
    public String f143875e;

    /* renamed from: f, reason: collision with root package name */
    public int f143876f;

    public m3(WalletOfflineCoinPurseUI.AnonymousClass1 anonymousClass1) {
    }

    public static void a(m3 m3Var, JSONObject jSONObject) {
        m3Var.f143871a = jSONObject.optString("icon_url");
        m3Var.f143872b = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        m3Var.f143873c = jSONObject.optString("tiny_app_username");
        m3Var.f143874d = jSONObject.optString("tiny_app_path");
        m3Var.f143875e = jSONObject.optString("h5_url");
        m3Var.f143876f = jSONObject.optInt("jump_type");
    }
}
