package com.tencent.mm.pluginsdk.model.app;

import android.content.ContentValues;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class m extends gl.l0 {
    public static final ht4.e0 Y1 = gl.l0.initAutoDBInfo(m.class);
    public Map X1;

    public m() {
        this.field_appId = "";
        this.field_appName = "";
        this.field_appDiscription = "";
        this.field_appIconUrl = "";
        this.field_appStoreUrl = "";
        this.field_appVersion = 0;
        this.field_appWatermarkUrl = "";
        this.field_packageName = "";
        this.field_status = 4;
        this.field_signature = "";
        this.field_modifyTime = 0L;
        this.field_appName_en = "";
        this.field_appName_tw = "";
        this.field_appName_hk = "";
        this.field_appDiscription_en = "";
        this.field_appDiscription_tw = "";
        this.field_appType = "";
        this.field_openId = "";
        this.field_authFlag = 0;
        this.field_appInfoFlag = 0;
        this.I = "";
        this.H = "";
        this.A = true;
        I0("");
        J0("");
        this.R = "";
        this.S = "";
        this.A = true;
    }

    public List K0(String str) throws JSONException {
        if (this.X1 == null && !x8.K0(this.field_packageInfos)) {
            try {
                JSONArray jSONArray = new JSONArray(this.field_packageInfos);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    String strOptString = jSONObject.optString("PackageName");
                    String strOptString2 = jSONObject.optString("AndroidSignature");
                    if (!x8.K0(strOptString) && !x8.K0(strOptString2)) {
                        if (this.X1 == null) {
                            this.X1 = new HashMap();
                        }
                        List arrayList = (List) ((HashMap) this.X1).get(strOptString);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(strOptString2);
                        ((HashMap) this.X1).put(strOptString, arrayList);
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfo", "getPackageInfos failed:" + e16.getMessage(), null);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        String str2 = this.field_packageName;
        if (str2 != null && str2.equals(str)) {
            arrayList2.add(this.field_signature);
        }
        Map map = this.X1;
        if (map != null && ((HashMap) map).containsKey(str)) {
            arrayList2.addAll((Collection) ((HashMap) this.X1).get(str));
        }
        return arrayList2;
    }

    public boolean L0() {
        return "wx7302cee7c7d6d7d6".equals(this.field_appId);
    }

    public boolean O0() {
        return this.field_serviceAppType != 0;
    }

    @Override // gl.l0, ht4.f0
    public ContentValues convertTo() {
        if (!x8.K0(this.field_appType) && (this.field_appType.startsWith("1") || this.field_appType.startsWith("6"))) {
            this.field_appType = "," + this.field_appType;
        }
        return super.convertTo();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return ((m) obj).field_appId.equals(this.field_appId);
        }
        return false;
    }

    @Override // gl.l0, ht4.f0
    public ht4.e0 getDBInfo() {
        return Y1;
    }

    public int hashCode() {
        return !x8.K0(this.field_appId) ? this.field_appId.hashCode() : super.hashCode();
    }

    public boolean k() {
        String[] strArrSplit;
        if (!x8.K0(this.field_appType) && (strArrSplit = this.field_appType.split(",")) != null && strArrSplit.length != 0) {
            for (String str : strArrSplit) {
                if (str.equals("1")) {
                    return true;
                }
            }
        }
        return false;
    }
}
