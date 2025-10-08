package com.tencent.mapsdk.internal;

import android.net.Uri;
import com.tencent.map.tools.net.http.HttpProxy;
import com.tencent.map.tools.net.http.HttpProxyRule;
import com.tencent.map.tools.net.processor.RequestProcessor;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;

/* loaded from: classes11.dex */
public final class mg implements RequestProcessor {

    /* renamed from: a, reason: collision with root package name */
    private final List<HttpProxyRule> f31856a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f31857b = false;

    private mg(List<HttpProxyRule> list) {
        this.f31856a = list;
    }

    public static mg a(List<HttpProxyRule> list) {
        return new mg(list);
    }

    private static mg b(List<HttpProxyRule> list) {
        return a(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    @Override // com.tencent.map.tools.net.processor.RequestProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onRequest(com.tencent.map.tools.net.NetRequest r8) {
        /*
            r7 = this;
            java.lang.String r0 = r8.url
            boolean r1 = r7.f31857b
            java.util.List<com.tencent.map.tools.net.http.HttpProxyRule> r2 = r7.f31856a
            if (r2 == 0) goto L67
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L67
            r2 = 0
            r4 = r0
            r3 = r2
        L11:
            java.util.List<com.tencent.map.tools.net.http.HttpProxyRule> r5 = r7.f31856a
            int r5 = r5.size()
            if (r2 >= r5) goto L2f
            java.util.List<com.tencent.map.tools.net.http.HttpProxyRule> r5 = r7.f31856a
            java.lang.Object r5 = r5.get(r2)
            com.tencent.map.tools.net.http.HttpProxyRule r5 = (com.tencent.map.tools.net.http.HttpProxyRule) r5
            boolean r6 = r5.match(r0)
            if (r6 == 0) goto L2c
            java.lang.String r4 = r5.replaceHost(r0)
            r3 = 1
        L2c:
            int r2 = r2 + 1
            goto L11
        L2f:
            if (r3 == 0) goto L67
            android.net.Uri r0 = android.net.Uri.parse(r4)
            java.lang.String r2 = r0.getHost()
            int r3 = r0.getPort()
            if (r3 < 0) goto L44
            r5 = 65535(0xffff, float:9.1834E-41)
            if (r3 <= r5) goto L55
        L44:
            java.lang.String r3 = "https"
            java.lang.String r0 = r0.getScheme()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L53
            r3 = 443(0x1bb, float:6.21E-43)
            goto L55
        L53:
            r3 = 80
        L55:
            java.net.InetSocketAddress r0 = new java.net.InetSocketAddress
            r0.<init>(r2, r3)
            com.tencent.map.tools.net.http.HttpProxy r2 = new com.tencent.map.tools.net.http.HttpProxy
            java.net.Proxy r3 = new java.net.Proxy
            java.net.Proxy$Type r5 = java.net.Proxy.Type.HTTP
            r3.<init>(r5, r0)
            r2.<init>(r3, r4, r1)
            goto L68
        L67:
            r2 = 0
        L68:
            r8.proxy = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.mg.onRequest(com.tencent.map.tools.net.NetRequest):void");
    }

    private HttpProxy a(String str, boolean z16) {
        List<HttpProxyRule> list = this.f31856a;
        if (list != null && !list.isEmpty()) {
            String strReplaceHost = str;
            boolean z17 = false;
            for (int i16 = 0; i16 < this.f31856a.size(); i16++) {
                HttpProxyRule httpProxyRule = this.f31856a.get(i16);
                if (httpProxyRule.match(str)) {
                    strReplaceHost = httpProxyRule.replaceHost(str);
                    z17 = true;
                }
            }
            if (z17) {
                Uri uri = Uri.parse(strReplaceHost);
                String host = uri.getHost();
                int port = uri.getPort();
                if (port < 0 || port > 65535) {
                    port = "https".equals(uri.getScheme()) ? h1.CTRL_INDEX : 80;
                }
                return new HttpProxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(host, port)), strReplaceHost, z16);
            }
        }
        return null;
    }
}
