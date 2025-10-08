package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;
import wq4.e55;

/* loaded from: classes10.dex */
public class h6 {

    /* renamed from: a, reason: collision with root package name */
    public final String f170275a;

    /* renamed from: b, reason: collision with root package name */
    public final String f170276b;

    /* renamed from: c, reason: collision with root package name */
    public final String f170277c;

    /* renamed from: d, reason: collision with root package name */
    public final String f170278d;

    /* renamed from: e, reason: collision with root package name */
    public final String f170279e;

    /* renamed from: f, reason: collision with root package name */
    public final String f170280f;

    /* renamed from: g, reason: collision with root package name */
    public final String f170281g;

    /* renamed from: h, reason: collision with root package name */
    public final String f170282h;

    /* renamed from: i, reason: collision with root package name */
    public final String f170283i;

    /* renamed from: j, reason: collision with root package name */
    public final int f170284j;

    /* renamed from: k, reason: collision with root package name */
    public final String f170285k;

    public h6(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("activity_change_info")) == null) {
            return;
        }
        this.f170275a = jSONObjectOptJSONObject.optString("url");
        this.f170276b = jSONObjectOptJSONObject.optString("wording");
        this.f170277c = jSONObjectOptJSONObject.optString("icon");
        this.f170278d = jSONObjectOptJSONObject.optString("btn_text");
        this.f170279e = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        jSONObjectOptJSONObject.optString("tinyapp_name");
        this.f170280f = jSONObjectOptJSONObject.optString("tinyapp_logo");
        this.f170281g = jSONObjectOptJSONObject.optString("tinyapp_desc");
        this.f170282h = jSONObjectOptJSONObject.optString("tinyapp_username");
        this.f170283i = jSONObjectOptJSONObject.optString("tinyapp_path");
        this.f170285k = jSONObjectOptJSONObject.optString("activity_tinyapp_btn_text");
    }

    public String toString() {
        return this.f170275a + " , " + this.f170276b + " , " + this.f170277c + " , " + this.f170278d + " , " + this.f170279e;
    }

    public h6(e55 e55Var) {
        wq4.x1 x1Var;
        if (e55Var == null || (x1Var = e55Var.f397956f) == null) {
            return;
        }
        this.f170275a = x1Var.f413902d;
        String str = x1Var.f413903e;
        this.f170276b = str;
        String str2 = x1Var.f413904f;
        this.f170277c = str2;
        String str3 = x1Var.f413905g;
        this.f170278d = str3;
        this.f170279e = x1Var.f413906h;
        this.f170282h = x1Var.f413907i;
        this.f170283i = x1Var.f413908m;
        this.f170284j = x1Var.f413909n;
        this.f170280f = str2;
        this.f170281g = str;
        this.f170285k = str3;
    }
}
