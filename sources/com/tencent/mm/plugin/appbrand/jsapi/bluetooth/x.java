package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.MonitoredBluetoothDeviceInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z f75633d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75634e;

    /* renamed from: f */
    public final /* synthetic */ int f75635f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        super(1);
        this.f75633d = zVar;
        this.f75634e = lVar;
        this.f75635f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        Object value = ((Result) obj).getValue();
        if (Result.m317isFailureimpl(value)) {
            value = null;
        }
        List list = (List) value;
        int i16 = this.f75635f;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75634e;
        z zVar = this.f75633d;
        if (list == null) {
            zVar.getClass();
            String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, zVar.u(str, jSONObject));
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put((JSONObject) ((oh5.n) ((MonitoredBluetoothDeviceInfo) it.next()).f73433z).getValue());
            }
            HashMap mapH = c1.h(new oh5.l("devices", jSONArray));
            zVar.getClass();
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            mapH.put("errno", 0);
            lVar.a(i16, zVar.t("ok", mapH));
        }
        return oh5.f0.f319900a;
    }
}
