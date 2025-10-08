package com.tencent.mm.plugin.exdevice.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.Parcelable;
import com.tencent.mapsdk.internal.cm;
import com.tencent.mm.autogen.events.ExDeviceLanDeviceStateChangeEvent;
import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class j1 {

    /* renamed from: a, reason: collision with root package name */
    public b2 f93384a;

    /* renamed from: b, reason: collision with root package name */
    public b2 f93385b;

    /* renamed from: c, reason: collision with root package name */
    public b2 f93386c;

    /* renamed from: d, reason: collision with root package name */
    public b2 f93387d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f93388e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f93389f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f93390g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f93391h;

    /* renamed from: i, reason: collision with root package name */
    public BroadcastReceiver f93392i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f93393j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f93394k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f93395l;

    /* renamed from: m, reason: collision with root package name */
    public int f93396m;

    public j1() {
        HashMap map = new HashMap();
        this.f93388e = map;
        HashMap map2 = new HashMap();
        this.f93389f = map2;
        HashMap map3 = new HashMap();
        this.f93390g = map3;
        this.f93391h = null;
        this.f93395l = false;
        this.f93393j = true;
        this.f93394k = true;
        map.clear();
        map2.clear();
        map3.clear();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        this.f93391h = context;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        if (this.f93392i == null) {
            this.f93392i = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceWCLanSDKUtil$LanStateChangeReceiver
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    Parcelable parcelableExtra;
                    if (!"android.net.wifi.STATE_CHANGE".equals(intent.getAction()) || (parcelableExtra = intent.getParcelableExtra("networkInfo")) == null) {
                        return;
                    }
                    boolean z16 = ((NetworkInfo) parcelableExtra).getState() == NetworkInfo.State.CONNECTED;
                    j1 j1Var = this.f93296a;
                    if (j1Var.f93394k || j1Var.f93393j != z16) {
                        ExDeviceLanDeviceStateChangeEvent exDeviceLanDeviceStateChangeEvent = new ExDeviceLanDeviceStateChangeEvent();
                        exDeviceLanDeviceStateChangeEvent.f51496g.f213385a = z16;
                        exDeviceLanDeviceStateChangeEvent.e();
                        j1Var.f93394k = false;
                        j1Var.f93393j = z16;
                    }
                }
            };
        }
        context.registerReceiver(this.f93392i, intentFilter);
        this.f93384a = new e1(this);
        this.f93387d = new f1(this);
        this.f93385b = new g1(this);
        this.f93386c = new h1(this);
    }

    public boolean a(boolean z16, String str) {
        if (str != null) {
            HashMap map = this.f93388e;
            if (map.containsKey(str)) {
                byte[] bArr = (byte[]) map.get(str);
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "open device!", null);
                        jSONObject.put("cmd", "open");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "close device!", null);
                        jSONObject.put("cmd", "close");
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("wxmsg_jsapi", jSONObject);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(cm.a_, jSONObject2);
                    if (Java2CExDevice.useWCLanDeviceServiceV2(bArr, jSONObject3.toString().getBytes()) != 0) {
                        return true;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "openOrCloseDevice error!", null);
                    return true;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", e16, "", new Object[0]);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "JSON encode failed in openOrCloseDevice", null);
                    return false;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "mDevClassInfo is null in openOrCloseDevice", null);
        return false;
    }
}
