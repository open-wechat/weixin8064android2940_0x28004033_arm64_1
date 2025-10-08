package com.tencent.mm.plugin.downloader.api;

import android.net.Uri;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.wx_extension.service.MainProcessIPCService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public abstract class f {

    /* renamed from: a */
    public static final String[] f91543a = {"dlied4.myapp.com", "dlied5.myapp.com"};

    /* renamed from: b */
    public static final Map f91544b = new ConcurrentHashMap();

    public static String a(String str) {
        String host = x8.K0(str) ? "" : Uri.parse(str).getHost();
        if (x8.K0(host) || !Arrays.asList(f91543a).contains(host)) {
            m2.j("MicroMsg.GameDownloadExtension", "domain is not dlied4/dlied5", null);
            return str;
        }
        IPCString iPCString = (IPCString) d0.f(MainProcessIPCService.f64459e, new IPCString(str), e.class);
        String strB = b(b(str, String.format("openid=%s", iPCString != null ? iPCString.f64406d : "")), "p=wechat");
        m2.j("MicroMsg.GameDownloadExtension", "after openid added, url: %s", strB);
        return strB;
    }

    public static String b(String str, String str2) {
        try {
            URI uri = new URI(str);
            String query = uri.getQuery();
            if (query != null) {
                str2 = query + "&" + str2;
            }
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), str2, uri.getFragment()).toString();
        } catch (URISyntaxException unused) {
            return str;
        }
    }

    public static synchronized void c(String str, String... strArr) {
        if (!x8.K0(str) && strArr != null) {
            for (int i16 = 0; i16 < strArr.length; i16++) {
                if (!x8.K0(strArr[i16])) {
                    ((ConcurrentHashMap) f91544b).put(strArr[i16], str);
                }
            }
        }
    }

    public static synchronized void d(String... strArr) {
        if (strArr != null) {
            for (int i16 = 0; i16 < strArr.length; i16++) {
                if (!x8.K0(strArr[i16])) {
                    ((ConcurrentHashMap) f91544b).remove(strArr[i16]);
                }
            }
        }
    }
}
