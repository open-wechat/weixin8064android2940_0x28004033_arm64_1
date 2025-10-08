package iv2;

import android.content.Context;
import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.gamesharecard.GameShareCardInfo;
import com.tencent.mm.plugin.gamesharecard.LiteAppBizDataInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class j extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString = jSONObject.optString("appId");
        String str2 = x8.K0(strOptString) ? str : strOptString;
        String strOptString2 = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        String strOptString3 = jSONObject.optString("query");
        String strOptString4 = jSONObject.optString("bizData");
        int iOptInt = jSONObject.optInt(oa.b.SOURCE);
        int iOptInt2 = jSONObject.optInt(DownloadInfo.PRIORITY);
        String strOptString5 = jSONObject.optString("gameShareId");
        String strOptString6 = jSONObject.optString("gameShareData");
        String strOptString7 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        int iOptInt3 = jSONObject.optInt("isVideo");
        int iOptInt4 = jSONObject.optInt("duration");
        String strOptString8 = jSONObject.optString("thumbUrl");
        GameShareCardInfo gameShareCardInfo = new GameShareCardInfo(new LiteAppBizDataInfo(str2, strOptString2, strOptString3, strOptString4, Integer.valueOf(iOptInt), iOptInt2), strOptString5, strOptString6, strOptString7, iOptInt3, iOptInt4, jSONObject.optString("srcId"), jSONObject.optString("desc"));
        vw2.g gVar = (vw2.g) bv4.n0.c(vw2.g.class);
        Context contextC = c();
        ((uw2.h) gVar).getClass();
        Intent intent = new Intent();
        String str3 = gameShareCardInfo.f133645g;
        if (str3 == null) {
            str3 = "";
        }
        intent.putExtra("Ksnsupload_title", str3);
        String str4 = gameShareCardInfo.f133649n;
        intent.putExtra("KContentObjDesc", str4 != null ? str4 : "");
        if (!x8.K0(strOptString8)) {
            if (strOptString8.startsWith("http")) {
                intent.putExtra("Ksnsupload_imgurl", strOptString8);
            } else {
                intent.putExtra("KsnsUpload_imgPath", strOptString8);
            }
        }
        intent.putExtra("Ksnsupload_type", 34);
        String str5 = gameShareCardInfo.f133648m;
        if (str5 != null && str5.length() > 0) {
            intent.putExtra("Ksnsupload_appid", str5);
        }
        intent.putExtra("ksnsis_gamesharecard", true);
        intent.putExtra("ksnsUpload_gameShareIsVideo", gameShareCardInfo.f133646h);
        intent.putExtra("ksnsUpload_gameShareData", gameShareCardInfo.f133644f);
        intent.putExtra("ksnsUpload_gameShareDuration", gameShareCardInfo.f133647i);
        intent.putExtra("ksnsUpload_gameShareId", gameShareCardInfo.f133643e);
        LiteAppBizDataInfo liteAppBizDataInfo = gameShareCardInfo.f133642d;
        intent.putExtra("KsnsUpload_LiteAppId", liteAppBizDataInfo.f133650d);
        intent.putExtra("KsnsUpload_LiteAppPath", liteAppBizDataInfo.f133651e);
        intent.putExtra("KsnsUpload_LiteAppQuery", liteAppBizDataInfo.f133652f);
        intent.putExtra("ksnsUpload_gameShareLiteAppBizData", liteAppBizDataInfo.f133653g);
        intent.putExtra("ksnsUpload_gameShareLiteAppPriority", liteAppBizDataInfo.f133655i);
        oq4.l.j(contextC, "sns", ".ui.SnsUploadUI", intent, null);
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
