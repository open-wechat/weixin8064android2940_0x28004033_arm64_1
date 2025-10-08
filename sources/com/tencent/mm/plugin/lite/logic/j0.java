package com.tencent.mm.plugin.lite.logic;

import android.content.Context;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.autogen.events.LiteAppPackageUpdateEvent;
import dl.ui;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class j0 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a */
    public final /* synthetic */ String f135353a;

    /* renamed from: b */
    public final /* synthetic */ String[] f135354b;

    /* renamed from: c */
    public final /* synthetic */ GetA8KeyRedirectEvent f135355c;

    /* renamed from: d */
    public final /* synthetic */ p0 f135356d;

    public j0(p0 p0Var, String str, String[] strArr, GetA8KeyRedirectEvent getA8KeyRedirectEvent) {
        this.f135356d = p0Var;
        this.f135353a = str;
        this.f135354b = strArr;
        this.f135355c = getA8KeyRedirectEvent;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        ((rd5.t0) rd5.t0.f344539d).B(new k0(this));
        LiteAppPackageUpdateEvent liteAppPackageUpdateEvent = new LiteAppPackageUpdateEvent();
        ui uiVar = liteAppPackageUpdateEvent.f51817g;
        uiVar.f214252a = false;
        uiVar.f214253b = str;
        liteAppPackageUpdateEvent.e();
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) throws JSONException {
        String str;
        LiteAppPackageUpdateEvent liteAppPackageUpdateEvent = new LiteAppPackageUpdateEvent();
        ui uiVar = liteAppPackageUpdateEvent.f51817g;
        uiVar.f214252a = true;
        uiVar.f214253b = wxaLiteAppInfo.appId;
        uiVar.f214254c = wxaLiteAppInfo.path;
        uiVar.f214255d = wxaLiteAppInfo.version;
        p0 p0Var = this.f135356d;
        String str2 = this.f135353a;
        p0Var.getClass();
        HashMap map = new HashMap();
        if (str2 != null && !str2.equals("")) {
            for (String str3 : str2.split("&")) {
                String[] strArrSplit = str3.split("=", 2);
                if (strArrSplit.length > 1) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("LiteAppDevQrCodeListener", "query2Map params split length unexpected! param:%s", str3);
                    map.put(strArrSplit[0], "");
                }
            }
        }
        if (map.containsKey("attach") && "1".equals(map.get("attach")) && map.containsKey("debug") && "1".equals(map.get("debug")) && map.containsKey("debugSvr")) {
            try {
                JSONObject jSONObject = new JSONObject();
                wxaLiteAppInfo.openOption = jSONObject;
                jSONObject.put("type", "debug");
                wxaLiteAppInfo.openOption.put("debugInfo", this.f135353a);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppDevQrCodeListener", "exception: ", e16.toString());
            }
            try {
                z0.r().T(wxaLiteAppInfo);
                ((rd5.t0) rd5.t0.f344539d).B(new j0$$a());
            } catch (Exception unused) {
                ((rd5.t0) rd5.t0.f344539d).B(new j0$$b());
            }
            liteAppPackageUpdateEvent.e();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("appId", wxaLiteAppInfo.appId);
        String str4 = this.f135354b[0];
        if (str4 != null) {
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, str4);
        }
        String str5 = this.f135354b[1];
        if (str5 != null) {
            bundle.putString("query", str5);
        }
        if (!"".equals(this.f135353a) && (str = this.f135353a) != null) {
            bundle.putString("qr_url_query_string", str);
        }
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = LiteAppOpenScene.QRCODE;
        bundle.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae((Context) this.f135355c.f51721g.f212491c.get(), bundle, true, false, null);
        p0.b(this.f135356d, this.f135355c);
        liteAppPackageUpdateEvent.e();
    }
}
