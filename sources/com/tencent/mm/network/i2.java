package com.tencent.mm.network;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes8.dex */
public class i2 {

    /* renamed from: a, reason: collision with root package name */
    public final HttpsURLConnection f67909a;

    public i2(String str) {
        URL url = new URL(str);
        this.f67909a = null;
        try {
            this.f67909a = (HttpsURLConnection) url.openConnection();
        } catch (MalformedURLException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMHttpsUrlConnection", "MalformedURLException : %s", e16.getMessage());
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMHttpsUrlConnection", "exception:%s", c4.c(e16));
        } catch (IOException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMHttpsUrlConnection", "IOException : %s", e17.getMessage());
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMHttpsUrlConnection", "exception:%s", c4.c(e17));
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMHttpsUrlConnection", "Exception :" + e18.getMessage(), null);
            boolean z18 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMHttpsUrlConnection", "exception:%s", c4.c(e18));
        }
    }

    public void a() throws IOException {
        HttpsURLConnection httpsURLConnection = this.f67909a;
        if (httpsURLConnection != null) {
            try {
                httpsURLConnection.getInputStream().close();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMHttpsUrlConnection", e16.getMessage(), null);
            }
            httpsURLConnection.disconnect();
        }
    }
}
