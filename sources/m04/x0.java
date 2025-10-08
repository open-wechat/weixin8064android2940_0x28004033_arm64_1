package m04;

import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class x0 {
    public static final String a(String str) {
        SnsMethodCalculate.markStartTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
        SnsInfo snsInfoD = d(str);
        if (snsInfoD == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.MaterialPathUtils", "getMediaPath, snsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
            return null;
        }
        q84 q84VarD = s5.d(snsInfoD, str);
        if (q84VarD == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.MaterialPathUtils", "getMediaPath, mediaObj is null", null);
            SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
            return null;
        }
        String strC = c(e(snsInfoD), q84VarD);
        SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
        return strC;
    }

    public static final String b(String str, q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
        if (q84Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.MaterialPathUtils", "getMediaPath, mediaObj is null", null);
            SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
            return null;
        }
        SnsInfo snsInfoD = d(str);
        if (snsInfoD == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.MaterialPathUtils", "getMediaPath, snsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
            return null;
        }
        String strC = c(e(snsInfoD), q84Var);
        SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
        return strC;
    }

    public static final String c(boolean z16, q84 media) {
        SnsMethodCalculate.markStartTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
        kotlin.jvm.internal.o.g(media, "media");
        if (z16) {
            String str = f6.d(l4.ga(), media.f408099d) + pw3.x0.L(media);
            SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
            return str;
        }
        String strD = f6.d(l4.ga(), media.f408099d);
        kotlin.jvm.internal.o.f(strD, "getMediaFilePath(...)");
        String strT = pw3.x0.T(media);
        kotlin.jvm.internal.o.f(strT, "getSnsSightName(...)");
        String strConcat = strD.concat(strT);
        SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
        return strConcat;
    }

    public static final SnsInfo d(String str) {
        SnsInfo snsInfoJ1;
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
        try {
            snsInfoJ1 = l4.ic().J1(str);
        } catch (Exception unused) {
            snsInfoJ1 = null;
        }
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
        return snsInfoJ1;
    }

    public static final boolean e(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("isPhotoType", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        if (snsInfo.getTimeLine().ContentObj == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.MaterialPathUtils", "isPhotoType, contentObj is null", null);
            SnsMethodCalculate.markEndTimeMs("isPhotoType", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
            return false;
        }
        boolean zIsPhoto = snsInfo.isPhoto();
        SnsMethodCalculate.markEndTimeMs("isPhotoType", "com.tencent.mm.plugin.sns.ui.sheet.MaterialPathUtils");
        return zIsPhoto;
    }
}
