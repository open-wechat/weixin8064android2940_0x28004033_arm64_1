package com.tencent.mm.plugin.scanner;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f149319a = new a();

    /* renamed from: b */
    public static long f149320b;

    public final String a(String str) {
        if (!x8.K0(str)) {
            try {
                return URLEncoder.encode(str, ProtocolPackage.ServerEncoding);
            } catch (UnsupportedEncodingException e16) {
                m2.e("MicroMsg.AppBrandQRCodeScanReport", "URLEncode fail, throw : %s", e16.getMessage());
            }
        }
        return str;
    }

    public final void b(String str, int i16, String str2, boolean z16, String str3, int i17, String str4, boolean z17, boolean z18, String str5) {
        if (!z18) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - f149320b < 1000) {
                return;
            } else {
                f149320b = jCurrentTimeMillis;
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22688, str, Integer.valueOf(i16), str2, Integer.valueOf(z16 ? 1 : 0), a(str3), a(str5), Integer.valueOf(z18 ? 1 : 0), Integer.valueOf(z17 ? 1 : 0), Integer.valueOf(y0.o(i17, str4) ? 1 : y0.l(i17, str4) ? 2 : y0.h(i17, str4) ? 3 : y0.j(i17, str4) ? 4 : y0.n(i17, str4) ? 5 : y0.i(i17, str4, true) ? 6 : y0.d(i17, str4) ? 7 : y0.g(i17, str4) ? 8 : 0), a(str4));
    }
}
