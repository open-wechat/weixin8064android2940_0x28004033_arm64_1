package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.DialogInterface;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f77501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f77502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f77503f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f77504g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f77505h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f77506i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f77507m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u7 f77508n;

    public n7(u7 u7Var, com.tencent.mm.plugin.appbrand.t8 t8Var, String str, String str2, String str3, String str4, String str5, int i16) {
        this.f77508n = u7Var;
        this.f77501d = t8Var;
        this.f77502e = str;
        this.f77503f = str2;
        this.f77504g = str3;
        this.f77505h = str4;
        this.f77506i = str5;
        this.f77507m = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        int i17 = this.f77507m;
        u7 u7Var = this.f77508n;
        u7Var.getClass();
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f77501d;
        com.tencent.mm.sdk.platformtools.x3.h(new m7(u7Var, t8Var));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", this.f77502e);
            jSONObject.put("taskUrl", this.f77503f);
            jSONObject.put("taskName", this.f77504g);
            jSONObject.put("fileMd5", this.f77505h);
            jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, this.f77506i);
            new JsApiLaunchApplicationDirectly$AddDownloadTaskStraightTask(u7Var, t8Var, i17, jSONObject).d();
            t8Var.a(i17, u7Var.o("ok:user downloaded app"));
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchApplicationDirectly", "launchApplication, download app fail", e16);
            t8Var.a(i17, u7Var.o("fail:download app fail"));
        }
    }
}
