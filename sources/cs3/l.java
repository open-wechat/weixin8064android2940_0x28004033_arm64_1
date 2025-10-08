package cs3;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import gl.d4;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class l implements com.tencent.mm.plugin.downloader.model.g1 {

    /* renamed from: d */
    public static final l f205792d = new l();

    /* renamed from: e */
    public static final Map f205793e = new LinkedHashMap();

    /* renamed from: f */
    public static final Map f205794f = new LinkedHashMap();

    /* renamed from: g */
    public static boolean f205795g;

    public static /* synthetic */ JSONObject c(l lVar, long j16, boolean z16, int i16, Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("ensureFileDownloadInfo$default", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        JSONObject jSONObjectA = lVar.a(j16, z16);
        SnsMethodCalculate.markEndTimeMs("ensureFileDownloadInfo$default", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        return jSONObjectA;
    }

    public final JSONObject a(long j16, boolean z16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("ensureFileDownloadInfo", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        Map map = f205793e;
        if (z16 || !map.containsKey(Long.valueOf(j16))) {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
            gVar.requireAccountInitialized();
            os1.a aVarO0 = gVar.f264692d.O0(j16);
            if (aVarO0 != null) {
                Long lValueOf = Long.valueOf(j16);
                SnsMethodCalculate.markStartTimeMs("convert", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", aVarO0.field_appId);
                jSONObject.put(d4.COL_ID, aVarO0.field_downloadId);
                jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, aVarO0.field_filePath);
                jSONObject.put("md5", aVarO0.field_md5);
                jSONObject.put("downloadedSize", aVarO0.field_downloadedSize);
                jSONObject.put("fileSize", aVarO0.field_fileSize);
                jSONObject.put("isAutoDownload", aVarO0.field_autoDownload);
                jSONObject.put("isAutoInstall", aVarO0.field_autoInstall);
                jSONObject.put("status", aVarO0.field_status);
                String str = aVarO0.field_packageName;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("pkg", str);
                jSONObject.put("fileType", aVarO0.field_fileType);
                jSONObject.put(DownloadInfo.FILENAME, aVarO0.field_fileName);
                jSONObject.put("downloaderType", aVarO0.field_downloaderType);
                String str2 = aVarO0.field_downloadUrl;
                jSONObject.put("url", str2 != null ? str2 : "");
                SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
                map.put(lValueOf, jSONObject);
            }
        }
        JSONObject jSONObject2 = (JSONObject) ((LinkedHashMap) map).get(Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("ensureFileDownloadInfo", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        return jSONObject2;
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onTaskFailed", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.Download", "the task failed, id is " + j16, null);
            JSONObject jSONObjectC = c(this, j16, false, 2, null);
            if (jSONObjectC != null) {
                jSONObjectC.put("state", "downloadFailed");
                f205792d.e(j16, jSONObjectC);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task info is null when failed, download id is " + j16, null);
            }
            h(j16);
            f205793e.remove(Long.valueOf(j16));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task onTaskFailed, error " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onTaskFailed", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }

    public final boolean d(long j16) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("hasCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        synchronized (this) {
            try {
                z16 = ((LinkedHashMap) f205794f).get(Long.valueOf(j16)) != null;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("hasCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("hasCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        return z16;
    }

    public final void e(long j16, JSONObject obj) {
        h0 h0Var;
        SnsMethodCalculate.markStartTimeMs("invokeCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        synchronized (this) {
            try {
                h0Var = (h0) ((LinkedHashMap) f205794f).get(Long.valueOf(j16));
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("invokeCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
                throw th6;
            }
        }
        if (h0Var != null) {
            a3 a3Var = (a3) h0Var;
            SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SnsAdJsApiFileDownloadCallback");
            kotlin.jvm.internal.o.g(obj, "obj");
            SnsMethodCalculate.markStartTimeMs("notify", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SnsAdJsApiFileDownloadCallback");
            try {
                com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.Download", "the callback event notified!!", null);
                bs3.a aVar = a3Var.f205735a;
                if (aVar != null) {
                    aVar.a("onDownloadStateChange", obj);
                }
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "there is an exception, " + th7.getMessage(), null);
            }
            SnsMethodCalculate.markEndTimeMs("notify", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SnsAdJsApiFileDownloadCallback");
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SnsAdJsApiFileDownloadCallback");
        }
        SnsMethodCalculate.markEndTimeMs("invokeCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onTaskFinished", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.Download", "the task finished, id is " + j16, null);
            JSONObject jSONObjectC = c(this, j16, false, 2, null);
            if (jSONObjectC != null) {
                jSONObjectC.put("state", "downloadFinished");
                jSONObjectC.put("progress", 100);
                f205792d.e(j16, jSONObjectC);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task info is null when finish, download id is " + j16, null);
            }
            h(j16);
            f205793e.remove(Long.valueOf(j16));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task onTaskFinished, error " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onTaskFinished", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }

    public final void g(long j16, h0 c16) {
        com.tencent.mm.plugin.downloader.model.r0 r0VarI;
        SnsMethodCalculate.markStartTimeMs("putCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        kotlin.jvm.internal.o.g(c16, "c");
        synchronized (this) {
            try {
                f205794f.put(Long.valueOf(j16), c16);
                if (!f205795g) {
                    if (((hx.v1) bv4.n0.c(hx.v1.class)) != null && (r0VarI = com.tencent.mm.plugin.downloader.model.r0.i()) != null) {
                        r0VarI.a(this);
                    }
                    f205795g = true;
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("putCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("putCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }

    public final void h(long j16) {
        com.tencent.mm.plugin.downloader.model.r0 r0VarI;
        SnsMethodCalculate.markStartTimeMs("removeCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        synchronized (this) {
            try {
                Map map = f205794f;
                map.remove(Long.valueOf(j16));
                if (map.isEmpty() && f205795g) {
                    if (((hx.v1) bv4.n0.c(hx.v1.class)) != null && (r0VarI = com.tencent.mm.plugin.downloader.model.r0.i()) != null) {
                        r0VarI.s(this);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.Download", "the download call back is removed", null);
                    f205795g = false;
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("removeCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("removeCallback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
        SnsMethodCalculate.markStartTimeMs("onTaskMd5Checking", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        SnsMethodCalculate.markEndTimeMs("onTaskMd5Checking", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onTaskProgressChanged", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        try {
            JSONObject jSONObjectA = a(j16, j17 == 0 || j18 == 0);
            if (jSONObjectA != null) {
                jSONObjectA.put("state", "downloadProgressChanged");
                jSONObjectA.put("downloadedSize", j17);
                long jOptLong = jSONObjectA.optLong("fileSize", j18);
                if (0 != jOptLong) {
                    jSONObjectA.put("progress", fi5.d.b(((j17 * 1.0f) / jOptLong) * 100));
                }
                f205792d.e(j16, jSONObjectA);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task info is null when progress changed, download id is " + j16, null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task onTaskProgressChanged, error " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onTaskProgressChanged", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onTaskResumed", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        try {
            JSONObject jSONObjectC = c(this, j16, false, 2, null);
            if (jSONObjectC != null) {
                jSONObjectC.put("state", "downloadResumed");
                f205792d.e(j16, jSONObjectC);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task info is null when resume, download id is " + j16, null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task onTaskResumed, error " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onTaskResumed", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onTaskPaused", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        try {
            JSONObject jSONObjectC = c(this, j16, false, 2, null);
            if (jSONObjectC != null) {
                jSONObjectC.put("state", "downloadPaused");
                f205792d.e(j16, jSONObjectC);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task info is null when removed, download id is " + j16, null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task onTaskPaused, error " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onTaskPaused", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onTaskStarted", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        try {
            JSONObject jSONObjectC = c(this, j16, false, 2, null);
            if (jSONObjectC != null) {
                jSONObjectC.put("state", "downloadStarted");
                f205792d.e(j16, jSONObjectC);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task info is null, download id is " + j16, null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task onTaskStarted, error " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onTaskStarted", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        oh5.f0 f0Var;
        com.tencent.mm.plugin.downloader.model.r0 r0VarI;
        SnsMethodCalculate.markStartTimeMs("onTaskRemoved", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.Download", "the task removed, id is " + j16, null);
            JSONObject jSONObjectC = c(this, j16, false, 2, null);
            if (jSONObjectC != null) {
                jSONObjectC.put("state", "downloadRemoved");
                l lVar = f205792d;
                lVar.e(j16, jSONObjectC);
                String strOptString = jSONObjectC.optString("url");
                if (strOptString == null) {
                    strOptString = "";
                }
                int iOptInt = jSONObjectC.optInt("downloaderType", 0);
                if (lVar.d(j16)) {
                    if ((strOptString.length() > 0) && 2 == iOptInt) {
                        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.Download", "it is going to delete tmp file of download file", null);
                        if (((hx.v1) bv4.n0.c(hx.v1.class)) != null && (r0VarI = com.tencent.mm.plugin.downloader.model.r0.i()) != null) {
                            r0VarI.f(strOptString);
                        }
                    }
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task info is null when removed, download id is " + j16, null);
            }
            h(j16);
            f205793e.remove(Long.valueOf(j16));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Download", "the task onTaskRemoved, error " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onTaskRemoved", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FileDownloadCallbackManager");
    }
}
