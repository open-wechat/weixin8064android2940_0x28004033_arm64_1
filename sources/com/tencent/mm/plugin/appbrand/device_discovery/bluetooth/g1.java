package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MonitoredBluetoothDeviceInfo f73456d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        super(0);
        this.f73456d = monitoredBluetoothDeviceInfo;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = this.f73456d;
        jSONObject.put("appid", monitoredBluetoothDeviceInfo.field_appId);
        jSONObject.put("bluetoothDeviceId", monitoredBluetoothDeviceInfo.field_bluetoothDeviceId);
        jSONObject.put("deviceId", monitoredBluetoothDeviceInfo.field_wechatToken);
        return jSONObject;
    }
}
