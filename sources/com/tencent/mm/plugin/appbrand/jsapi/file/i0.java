package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f76309e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f76310f;

    public i0(j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f76310f = j0Var;
        this.f76308d = lVar;
        this.f76309e = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76308d;
        if (lVar.isRunning()) {
            List<com.tencent.mm.plugin.appbrand.appstorage.s1> savedFileList = lVar.getFileSystem().getSavedFileList();
            JSONArray jSONArray = new JSONArray();
            if (savedFileList != null && savedFileList.size() > 0) {
                for (com.tencent.mm.plugin.appbrand.appstorage.s1 s1Var : savedFileList) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, s1Var.a());
                        jSONObject.put("size", s1Var.b());
                        jSONObject.put("createTime", TimeUnit.MILLISECONDS.toSeconds(s1Var.lastModified()));
                        jSONArray.put(jSONObject);
                    } catch (Exception unused) {
                    }
                }
            }
            HashMap map = new HashMap(1);
            map.put("fileList", jSONArray);
            lVar.a(this.f76309e, this.f76310f.r("ok", map));
        }
    }
}
