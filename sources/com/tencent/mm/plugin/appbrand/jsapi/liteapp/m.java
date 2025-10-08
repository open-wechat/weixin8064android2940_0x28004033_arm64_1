package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.s;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import i40.g0;
import org.json.JSONException;
import org.json.JSONObject;
import yr.b4;

/* loaded from: classes12.dex */
class m implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final l f76730d = new l();

    private m() {
    }

    public final long a(String str) {
        long jGenDataUuid = 0;
        if (x8.K0(str)) {
            return 0L;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            s sVar = new s();
            sVar.d(new k(this, jSONObject));
            LiteAppCenter.OpenExtraData openExtraData = new LiteAppCenter.OpenExtraData();
            openExtraData.store = sVar;
            jGenDataUuid = LiteAppCenter.genDataUuid();
            LiteAppCenter.setOpenExtraData(jGenDataUuid, openExtraData);
            return jGenDataUuid;
        } catch (JSONException e16) {
            m2.n("MicroMsg.JsApiOpenLiteApp", e16, "", new Object[0]);
            return jGenDataUuid;
        }
    }

    public final boolean b(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        if (str2 == null || str2.isEmpty()) {
            return true;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        for (int i16 = 0; i16 < iMin; i16++) {
            if (!strArrSplit[i16].equals(strArrSplit2[i16])) {
                if (strArrSplit[i16].length() > strArrSplit2[i16].length()) {
                    return true;
                }
                return strArrSplit[i16].length() >= strArrSplit2[i16].length() && strArrSplit[i16].compareTo(strArrSplit2[i16]) > 0;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiOpenLiteApp$OpenLiteAppData jsApiOpenLiteApp$OpenLiteAppData = (JsApiOpenLiteApp$OpenLiteAppData) obj;
        try {
            String str = jsApiOpenLiteApp$OpenLiteAppData.f76705d;
            String str2 = jsApiOpenLiteApp$OpenLiteAppData.f76706e;
            String str3 = jsApiOpenLiteApp$OpenLiteAppData.f76707f;
            String str4 = jsApiOpenLiteApp$OpenLiteAppData.f76708g;
            Boolean bool = jsApiOpenLiteApp$OpenLiteAppData.f76709h;
            Boolean bool2 = jsApiOpenLiteApp$OpenLiteAppData.f76710i;
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).ob(7, null);
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).getClass();
            com.tencent.mm.plugin.lite.p.f135520a.d();
            int iIndexOf = str.indexOf("@game");
            String strSubstring = iIndexOf >= 0 ? str.substring(0, iIndexOf) : str;
            if (jsApiOpenLiteApp$OpenLiteAppData.f76711m.booleanValue()) {
                i iVar = new i(this);
                l lVar = f76730d;
                lVar.f76727a = str4;
                lVar.f76728b = iVar;
                IListener iListener = lVar.f76729c;
                iListener.dead();
                iListener.alive();
                m2.j("MicroMsg.JsApiOpenLiteApp", "add app data callback. waAppId: %s", str4);
                ((t51.s) ((b4) n0.c(b4.class))).aa(str4, iVar);
            }
            WxaLiteAppInfo wxaLiteAppInfoZb = ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Zb(strSubstring);
            if (wxaLiteAppInfoZb != null && str2 != null && !str2.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, wxaLiteAppInfoZb.path);
                bundle.putString("appId", str);
                bundle.putString("signatureKey", wxaLiteAppInfoZb.signatureKey);
                if (b(str2, ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).hc(wxaLiteAppInfoZb.path, strSubstring, wxaLiteAppInfoZb.signatureKey))) {
                    bool = Boolean.TRUE;
                    bool2 = bool;
                }
            }
            if (wxaLiteAppInfoZb == null) {
                bool = Boolean.TRUE;
                bool2 = bool;
            }
            if (!bool.booleanValue()) {
                rVar.a(new IPCLong(a(str3)));
            } else if (bool2.booleanValue()) {
                ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Ma(str, bool2.booleanValue(), false, new j(this, rVar, str3));
            } else {
                ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Ma(str, bool2.booleanValue(), true, null);
                rVar.a(new IPCLong(a(str3)));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiOpenLiteApp", e16, "OpenLiteApp exception", new Object[0]);
            rVar.a(new IPCLong(-1L));
        }
    }
}
