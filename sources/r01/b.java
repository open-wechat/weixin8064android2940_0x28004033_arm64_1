package r01;

import android.util.Log;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class b {
    public static String a(ry2.b bVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (bVar == null) {
            return jSONObject.toString();
        }
        try {
            jSONObject.put("type", bVar.f350664e);
            String str = bVar.f350664e;
            if (str == null || !str.equals("1")) {
                jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bVar.f350665f);
                String str2 = bVar.f350667h;
                if (str2 != null) {
                    jSONObject.put("taxNumber", str2);
                } else {
                    jSONObject.put("taxNumber", "");
                }
                String str3 = bVar.f350674r;
                if (str3 != null) {
                    jSONObject.put("companyAddress", str3);
                } else {
                    jSONObject.put("companyAddress", "");
                }
                String str4 = bVar.f350671o;
                if (str4 != null) {
                    jSONObject.put("telephone", str4);
                } else {
                    jSONObject.put("telephone", "");
                }
                String str5 = bVar.f350669m;
                if (str5 != null) {
                    jSONObject.put("bankName", str5);
                } else {
                    jSONObject.put("bankName", "");
                }
                String str6 = bVar.f350668i;
                if (str6 != null) {
                    jSONObject.put("bankAccount", str6);
                } else {
                    jSONObject.put("bankAccount", "");
                }
            } else {
                jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bVar.f350666g);
                jSONObject.put("taxNumber", "");
                jSONObject.put("companyAddress", "");
                jSONObject.put("telephone", "");
                jSONObject.put("bankName", "");
                jSONObject.put("bankAccount", "");
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.InvoiceUtil", "put json value error : %s", Log.getStackTraceString(e16));
        }
        return jSONObject.toString();
    }
}
