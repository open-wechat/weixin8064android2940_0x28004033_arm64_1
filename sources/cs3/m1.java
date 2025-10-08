package cs3;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class m1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) throws JSONException {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryDownloadTask");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        long jOptLong = data.optLong(d4.COL_ID);
        String strOptString = data.optString("appId");
        if (jOptLong <= 0) {
            if (strOptString == null || strOptString.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.QueryDownload", "the download id and app id are all empty!", null);
                b(g("the download id and app id are all empty!"));
                SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryDownloadTask");
                return;
            }
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        os1.b bVar = gVar.f264692d;
        os1.a aVarG0 = !(strOptString == null || strOptString.length() == 0) ? bVar.G0(strOptString) : bVar.O0(jOptLong);
        if (aVarG0 != null) {
            SnsMethodCalculate.markStartTimeMs("convert", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryDownloadTask");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", aVarG0.field_appId);
            jSONObject.put(d4.COL_ID, aVarG0.field_downloadId);
            jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, aVarG0.field_filePath);
            jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_FILENAME, aVarG0.field_fileName);
            jSONObject.put("md5", aVarG0.field_md5);
            jSONObject.put("downloadedSize", aVarG0.field_downloadedSize);
            jSONObject.put("totalSize", aVarG0.field_totalSize);
            jSONObject.put("fileSize", aVarG0.field_fileSize);
            jSONObject.put("isAutoDownload", aVarG0.field_autoDownload);
            jSONObject.put("isAutoInstall", aVarG0.field_autoInstall);
            jSONObject.put("status", aVarG0.field_status);
            SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryDownloadTask");
            m(jSONObject);
            b(jSONObject);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.QueryDownload", "query download info failed!!", null);
            b(bs3.d.k(this, -1, "query download info failed!!", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryDownloadTask");
    }
}
