package sg5;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qqmusic.business.lyricnew.QRCDesDecrypt;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import di5.l;
import java.util.Map;
import ld2.k1;
import ld2.l1;
import ph5.c1;
import wk5.n0;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f356080a;

    public a(l lVar) {
    }

    public final String a(String str) throws Throwable {
        if (str == null || n0.K(str)) {
            return str;
        }
        String strDecrypt = QRCDesDecrypt.INSTANCE.getInstance().decrypt(str);
        synchronized (a.class) {
            if (!this.f356080a) {
                this.f356080a = true;
                oh5.l[] lVarArr = new oh5.l[2];
                lVarArr[0] = new oh5.l(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, !(strDecrypt == null || strDecrypt.length() == 0) ? "0" : "-1");
                lVarArr[1] = new oh5.l("type", "decryptText");
                Map mapJ = c1.j(lVarArr);
                l1.f297701a.a(k1.f297693g, mapJ);
                m2.j("LiveKTVResourceUtil", "decodeReportLoad: " + mapJ, null);
            }
        }
        return strDecrypt;
    }
}
