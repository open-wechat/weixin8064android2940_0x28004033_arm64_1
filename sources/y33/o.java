package y33;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import java.io.UnsupportedEncodingException;

/* loaded from: classes8.dex */
public abstract class o {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(String str, String str2, String str3, String str4, long j16, long j17, int i16, int i17, int i18, String str5, String str6) throws UnsupportedEncodingException {
        String strB;
        s33.a aVar = s33.a.None;
        try {
            strB = r0.b(str4, ProtocolPackage.ServerEncoding);
        } catch (UnsupportedEncodingException unused) {
            m2.s("MicroMsg.MagicBrush.Report.kv_27740", "kv_27740 report UnsupportedEncodingException", null);
            strB = str4;
        }
        Context context = a3.f181960a;
        s33.a aVar2 = s33.a.Unknown;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    aVar2 = aVar;
                } else if (activeNetworkInfo.getType() == 1) {
                    aVar2 = s33.a.Wifi;
                } else if (activeNetworkInfo.getSubtype() == 2 || activeNetworkInfo.getSubtype() == 1 || activeNetworkInfo.getSubtype() == 4) {
                    aVar2 = s33.a.Mobile_2g;
                } else if (activeNetworkInfo.getSubtype() >= 5 && activeNetworkInfo.getSubtype() < 13) {
                    aVar2 = s33.a.Mobile_3g;
                } else if (activeNetworkInfo.getSubtype() >= 13 && activeNetworkInfo.getSubtype() < 20) {
                    aVar2 = s33.a.Mobile_4g;
                } else if (activeNetworkInfo.getSubtype() >= 20) {
                    aVar2 = s33.a.Mobile_5g;
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MagicBrushNetworkUtil", e16, "", new Object[0]);
        }
        g0.INSTANCE.c(27740, str, aVar2 != aVar ? aVar2.f351682d : "offline", str2, strB, str3, Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str5, str6);
        m2.g();
    }
}
