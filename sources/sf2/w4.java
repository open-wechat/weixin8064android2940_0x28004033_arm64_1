package sf2;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes2.dex */
public final class w4 {
    public w4(kotlin.jvm.internal.i iVar) {
    }

    public final y4 a(String jsonString, z4 source) {
        lf0.g gVarB;
        lf0.g gVarB2;
        kotlin.jvm.internal.o.g(jsonString, "jsonString");
        kotlin.jvm.internal.o.g(source, "source");
        try {
            lf0.g gVar = new lf0.g(jsonString);
            gVarB = gVar.b("commodity");
            gVarB2 = gVar.b("ecActivity");
        } catch (Exception unused) {
        }
        if (gVarB != null) {
            lf0.g gVarB3 = gVarB.b("fullPage");
            String strOptString = gVarB3 != null ? gVarB3.optString("appid") : null;
            String str = strOptString == null ? "" : strOptString;
            String strOptString2 = gVarB3.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            String str2 = strOptString2 == null ? "" : strOptString2;
            String strOptString3 = gVarB.optString("productId", "");
            String strOptString4 = gVarB.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
            kotlin.jvm.internal.o.d(strOptString4);
            kotlin.jvm.internal.o.d(strOptString3);
            return new y4(strOptString4, strOptString3, str, str2, source, null, 0, "");
        }
        if (gVarB2 != null) {
            lf0.g gVarB4 = gVarB2.b("fullPage");
            if (gVarB4 == null) {
                gVarB4 = gVarB2.b("halfPage");
            }
            String strOptString5 = gVarB4 != null ? gVarB4.optString("appid", "") : null;
            if (strOptString5 == null) {
                strOptString5 = "";
            }
            String strOptString6 = gVarB4 != null ? gVarB4.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "") : null;
            String str3 = strOptString6 == null ? "" : strOptString6;
            String strOptString7 = gVarB2.optString("ecActivityId", "");
            String strOptString8 = gVarB2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
            String strOptString9 = gVarB2.optString("iconUrl", "");
            lf0.g gVarB5 = gVarB2.b("jumpInfoConfig");
            int iOptInt = gVarB5 != null ? gVarB5.optInt("businessType", 0) : 0;
            lf0.g gVarB6 = gVarB2.b("jumpInfoConfig");
            String strOptString10 = gVarB6 != null ? gVarB6.optString("extInfo", "") : null;
            String str4 = strOptString10 == null ? "" : strOptString10;
            kotlin.jvm.internal.o.d(strOptString8);
            kotlin.jvm.internal.o.d(strOptString7);
            return new y4(strOptString8, strOptString7, strOptString5, str3, source, strOptString9, iOptInt, str4);
        }
        return null;
    }
}
