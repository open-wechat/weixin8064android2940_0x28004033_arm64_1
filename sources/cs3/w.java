package cs3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vv;
import wq4.xv;

/* loaded from: classes4.dex */
public final class w extends ot3.s {

    /* renamed from: e */
    public final /* synthetic */ di5.p f205859e;

    /* renamed from: f */
    public final /* synthetic */ String f205860f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(di5.p pVar, String str) {
        super(1210);
        this.f205859e = pVar;
        this.f205860f = str;
    }

    @Override // ot3.s
    public void b(int i16, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        com.tencent.mm.protobuf.f fVarA;
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo$request$1");
        di5.p pVar = this.f205859e;
        if (i16 == 0 && (n1Var instanceof vx3.b)) {
            try {
                fVarA = ot3.t.a(n1Var);
            } catch (Throwable unused) {
            }
            if (!(fVarA instanceof xv)) {
                fVarA = null;
            }
            xv xvVar = (xv) fVarA;
            String str = xvVar != null ? xvVar.f414659e : null;
            if (str == null) {
                str = "";
            }
            vv vvVar = xvVar != null ? xvVar.f414658d : null;
            if (TextUtils.isEmpty(str) && vvVar == null) {
                pVar.invoke(-1, new JSONObject());
            } else {
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("redirectUrl", str);
                }
                if (vvVar != null) {
                    String str2 = vvVar.f412888u;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put("wxAppName", str2);
                    String str3 = vvVar.f412886s;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject.put("wxAppMD5", str3);
                    String str4 = vvVar.f412887t;
                    if (str4 == null) {
                        str4 = "";
                    }
                    jSONObject.put("wxAppUrl", str4);
                    jSONObject.put("wxFileSize", vvVar.f412889v);
                    String str5 = vvVar.f412885r;
                    if (str5 == null) {
                        str5 = "";
                    }
                    jSONObject.put("wxApkId", str5);
                    String str6 = vvVar.f412890w;
                    if (str6 == null) {
                        str6 = "";
                    }
                    jSONObject.put("wxIconUrl", str6);
                    String str7 = vvVar.f412877g;
                    if (str7 == null) {
                        str7 = "";
                    }
                    jSONObject.put("appName", str7);
                    String str8 = vvVar.f412875e;
                    if (str8 == null) {
                        str8 = "";
                    }
                    jSONObject.put("appMD5", str8);
                    String str9 = vvVar.f412876f;
                    if (str9 == null) {
                        str9 = "";
                    }
                    jSONObject.put("appUrl", str9);
                    jSONObject.put("fileSize", vvVar.f412880m);
                    String str10 = vvVar.f412881n;
                    if (str10 == null) {
                        str10 = "";
                    }
                    jSONObject.put("iconUrl", str10);
                    jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.APKID, vvVar.f412874d);
                    String str11 = vvVar.f412882o;
                    if (str11 == null) {
                        str11 = this.f205860f;
                    }
                    jSONObject.put("pkgName", str11);
                    String str12 = vvVar.A;
                    if (str12 == null) {
                        str12 = "";
                    }
                    jSONObject.put("developer", str12);
                    String str13 = vvVar.f412892y;
                    if (str13 == null) {
                        str13 = "";
                    }
                    jSONObject.put("permissionsUrl", str13);
                    String str14 = vvVar.f412893z;
                    if (str14 == null) {
                        str14 = "";
                    }
                    jSONObject.put("privacyUrl", str14);
                    String str15 = vvVar.f412884q;
                    if (str15 == null) {
                        str15 = "";
                    }
                    jSONObject.put("versionName", str15);
                    jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE, vvVar.f412883p);
                    String str16 = vvVar.f412879i;
                    if (str16 == null) {
                        str16 = "";
                    }
                    jSONObject.put("categoryName", str16);
                    String str17 = vvVar.B;
                    if (str17 == null) {
                        str17 = "";
                    }
                    jSONObject.put("descLink", str17);
                    String str18 = vvVar.C;
                    jSONObject.put("integratePkgInfo", str18 != null ? str18 : "");
                }
                pVar.invoke(0, jSONObject);
            }
        } else {
            pVar.invoke(-1, new JSONObject());
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo$request$1");
    }
}
