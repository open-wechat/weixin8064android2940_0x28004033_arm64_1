package com.tencent.mm.wallet_core.model;

import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class o1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f200601a;

    /* renamed from: b, reason: collision with root package name */
    public final String f200602b;

    /* renamed from: c, reason: collision with root package name */
    public final String f200603c;

    /* renamed from: d, reason: collision with root package name */
    public final int f200604d;

    public o1(JSONObject jSONObject) {
        this.f200601a = "";
        this.f200602b = "";
        this.f200603c = "";
        this.f200604d = 0;
        jSONObject.optString(TPDownloadProxyEnum.USER_DEVICE_ID);
        this.f200601a = jSONObject.optString("device_name");
        this.f200602b = jSONObject.optString("device_os");
        this.f200604d = jSONObject.optInt("Is_cur_device");
        this.f200603c = jSONObject.optString("crt_no");
        i iVar = i.values()[jSONObject.optInt("cert_encrypt_type")];
    }
}
