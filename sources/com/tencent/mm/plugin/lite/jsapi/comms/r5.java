package com.tencent.mm.plugin.lite.jsapi.comms;

import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class r5 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException, NoSuchAlgorithmException {
        dm.j jVar;
        if (jSONObject == null) {
            this.f134947f.a("fail:data is null");
            com.tencent.mm.sdk.platformtools.m2.e("UploadToCommonCDN", "data is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("UploadToCommonCDN", "JsApiUploadToCommonCDN data=" + jSONObject, null);
        int iOptInt = jSONObject.optInt("appType");
        int iOptInt2 = jSONObject.optInt("fileType");
        String key = jSONObject.optString("fileKey");
        String strOptString = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        String strOptString2 = jSONObject.optString("thumbFilePath");
        boolean zOptBoolean = jSONObject.optBoolean("isStorageMode");
        jSONObject.optInt("snsUploadVersion");
        String strOptString3 = jSONObject.optString("action");
        if (TextUtils.isEmpty(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.s("UploadToCommonCDN", "filePath invalid", null);
            this.f134947f.a("fail:filePath invalid");
            return;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jc(strOptString)) {
                strOptString = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, strOptString);
            } else {
                if (strOptString.startsWith("/")) {
                    strOptString = strOptString.substring(1);
                }
                strOptString = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zb(str).path + "/" + strOptString;
            }
            if (strOptString.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("UploadToCommonCDN", "get full file path fail: ".concat(strOptString), null);
                this.f134947f.a("fail:get full file path fail");
                return;
            }
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jc(strOptString2)) {
                strOptString2 = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, strOptString2);
            }
            if (strOptString2.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("UploadToCommonCDN", "get full thumb file path fail: " + strOptString, null);
                this.f134947f.a("fail:get full thumb file path fail");
                return;
            }
        }
        if (TextUtils.isEmpty(key)) {
            key = rj.k.g(strOptString.getBytes());
        }
        if (strOptString3.equals("cancel")) {
            if (CdnLogic.cancelUploadTaskWithResult(key, new CdnLogic.C2CUploadResult()) == 0) {
                this.f134947f.a("fail:cancel succeed");
                HashMap map = s03.a.f351338a;
                kotlin.jvm.internal.o.g(key, "key");
                HashMap map2 = s03.a.f351338a;
                dm.l lVar = (dm.l) map2.get(key);
                if (lVar != null && (jVar = lVar.f214949f) != null) {
                    dm.f fVar = new dm.f();
                    fVar.field_finishedLength = lVar.f214963r1;
                    dm.g gVar = new dm.g();
                    gVar.field_retCode = -10008;
                    jVar.N5(key, 0, fVar, gVar, false);
                }
                map2.remove(key);
                return;
            }
            return;
        }
        dm.l lVar2 = new dm.l();
        lVar2.f214947d = "task_JsApiUploadToCommonCDN";
        lVar2.field_fileType = iOptInt2;
        lVar2.field_bzScene = 2;
        lVar2.field_appType = iOptInt;
        lVar2.field_mediaId = key;
        lVar2.field_fullpath = strOptString;
        lVar2.field_thumbpath = strOptString2;
        lVar2.field_needStorage = zOptBoolean;
        lVar2.f214949f = new q5(this);
        if (!((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar2)) {
            this.f134947f.a("fail:cdn com call error");
            return;
        }
        HashMap map3 = s03.a.f351338a;
        HashMap map4 = s03.a.f351338a;
        String field_mediaId = lVar2.field_mediaId;
        kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
        map4.put(field_mediaId, lVar2);
    }
}
