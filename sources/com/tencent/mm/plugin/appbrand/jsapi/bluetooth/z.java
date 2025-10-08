package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.MonitoredBluetoothDeviceInfo;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class z extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1089;
    public static final String NAME = "operateGlobalMonitoredBluetoothDevice";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        h21.o0 o0VarI0;
        WxaPkgWrappingInfo wxaPkgWrappingInfo;
        boolean z16;
        String str3;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (yVar == null) {
            return;
        }
        e eVarB = b.b(yVar.getAppId());
        if (eVarB == null) {
            m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "invoke, may not open ble", null);
            str3 = TextUtils.isEmpty(null) ? "fail:not init" : null;
            str2 = str3 != null ? str3 : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1500101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (!eVarB.f75553e) {
            m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "invoke, may not open ble background", null);
            str3 = TextUtils.isEmpty(null) ? "fail:not init" : null;
            str2 = str3 != null ? str3 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 1500101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            yVar.a(i16, u(str2, jSONObject3));
            return;
        }
        m2.j("MicroMsg.AppBrand.MonitoredBluetoothDevices", "invoke, data: " + jSONObject, null);
        if (jSONObject == null) {
            str3 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str3 != null ? str3 : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 101);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            yVar.a(i16, u(str2, jSONObject4));
            return;
        }
        String strOptString = jSONObject.optString("type");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            str = "fail:jsapi invalid request data";
            if (iHashCode == -1335458389) {
                if (strOptString.equals("delete")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject == null) {
                        m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "invoke, innerData is null", null);
                        String str7 = TextUtils.isEmpty(null) ? str : null;
                        str2 = str7 != null ? str7 : "";
                        String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        JSONObject jSONObject5 = new JSONObject();
                        try {
                            jSONObject5.put("errno", 101);
                        } catch (Exception e19) {
                            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
                        }
                        yVar.a(i16, u(str2, jSONObject5));
                        return;
                    }
                    String appId = yVar.getAppId();
                    if (appId == null || appId.length() == 0) {
                        m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "doDelete, appId is empty", null);
                        String str9 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                        str2 = str9 != null ? str9 : "";
                        String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        JSONObject jSONObject6 = new JSONObject();
                        try {
                            jSONObject6.put("errno", 4);
                        } catch (Exception e26) {
                            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
                        }
                        yVar.a(i16, u(str2, jSONObject6));
                        return;
                    }
                    String strOptString2 = jSONObjectOptJSONObject.optString("deviceId");
                    if (strOptString2 == null || strOptString2.length() == 0) {
                        m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "doDelete, wechatToken is empty", null);
                        str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
                        str2 = str != null ? str : "";
                        String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        JSONObject jSONObject7 = new JSONObject();
                        try {
                            jSONObject7.put("errno", 101);
                        } catch (Exception e27) {
                            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e27);
                        }
                        yVar.a(i16, u(str2, jSONObject7));
                    }
                    com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u uVar = com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u.f73532a;
                    kotlin.jvm.internal.o.d(appId);
                    kotlin.jvm.internal.o.d(strOptString2);
                    uVar.a(appId, strOptString2, new w(yVar, i16, this));
                    return;
                }
                return;
            }
            if (iHashCode == -1249367445) {
                if (strOptString.equals("getAll")) {
                    com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u.f73532a.b(new x(this, yVar, i16));
                    return;
                }
                return;
            }
            if (iHashCode == 113762 && strOptString.equals("set")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject2 == null) {
                    m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "invoke, innerData is null", null);
                    String str12 = TextUtils.isEmpty(null) ? str : null;
                    str2 = str12 != null ? str12 : "";
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject8 = new JSONObject();
                    try {
                        jSONObject8.put("errno", 101);
                    } catch (Exception e28) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e28);
                    }
                    yVar.a(i16, u(str2, jSONObject8));
                    return;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("monitoredDeviceInfo");
                if (jSONObjectOptJSONObject3 == null) {
                    m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "doSet, deviceInfoJsonObj is null", null);
                    String str14 = TextUtils.isEmpty(null) ? str : null;
                    str2 = str14 != null ? str14 : "";
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject9 = new JSONObject();
                    try {
                        jSONObject9.put("errno", 101);
                    } catch (Exception e29) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e29);
                    }
                    yVar.a(i16, u(str2, jSONObject9));
                    return;
                }
                MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = new MonitoredBluetoothDeviceInfo();
                try {
                    monitoredBluetoothDeviceInfo.field_appId = jSONObjectOptJSONObject3.getString("appid");
                    monitoredBluetoothDeviceInfo.field_bluetoothDeviceId = jSONObjectOptJSONObject3.getString("bluetoothDeviceId");
                    monitoredBluetoothDeviceInfo.field_wechatToken = jSONObjectOptJSONObject3.getString("deviceId");
                    monitoredBluetoothDeviceInfo.field_versionType = com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.a(jSONObjectOptJSONObject3.optString("envVersion"), com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.RELEASE).f77340d;
                    monitoredBluetoothDeviceInfo.field_entryPackage = jSONObjectOptJSONObject3.optString("entryPackage");
                } catch (Exception e36) {
                    p21.a.f323746a.b("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfo", "fromJson fail since " + e36);
                }
                AppBrandRuntime runtime = yVar.getRuntime();
                if (runtime == null || (o0VarI0 = runtime.i0()) == null || (wxaPkgWrappingInfo = o0VarI0.f258277r) == null) {
                    m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "doSet, curVersionType is null", null);
                    String str16 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                    str2 = str16 != null ? str16 : "";
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject10 = new JSONObject();
                    try {
                        jSONObject10.put("errno", 4);
                    } catch (Exception e37) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e37);
                    }
                    yVar.a(i16, u(str2, jSONObject10));
                    return;
                }
                int i17 = wxaPkgWrappingInfo.f71036d;
                if (1 == i17 || 2 == i17) {
                    z16 = false;
                } else {
                    z16 = false;
                    monitoredBluetoothDeviceInfo.field_versionType = 0;
                }
                String appId2 = yVar.getAppId();
                if ((appId2 == null || appId2.length() == 0) ? true : z16) {
                    m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "doSet, appId is empty", null);
                    String str18 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                    str2 = str18 != null ? str18 : "";
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject11 = new JSONObject();
                    try {
                        jSONObject11.put("errno", 4);
                    } catch (Exception e38) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e38);
                    }
                    yVar.a(i16, u(str2, jSONObject11));
                    return;
                }
                monitoredBluetoothDeviceInfo.field_appId = appId2;
                if (monitoredBluetoothDeviceInfo.isValid()) {
                    com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u.f73532a.c(monitoredBluetoothDeviceInfo, new y(yVar, i16, this));
                    return;
                }
                m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "doSet, deviceInfo is invalid", null);
                String str20 = TextUtils.isEmpty(null) ? str : null;
                str2 = str20 != null ? str20 : "";
                String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject12 = new JSONObject();
                try {
                    jSONObject12.put("errno", 101);
                } catch (Exception e39) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e39);
                }
                yVar.a(i16, u(str2, jSONObject12));
            }
        }
    }
}
