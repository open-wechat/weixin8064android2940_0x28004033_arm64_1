package xp4;

import android.net.Uri;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.security.NoSuchAlgorithmException;
import java.util.Set;
import tq4.lf;

/* loaded from: classes14.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public HttpURLConnection f426179a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f426180b;

    /* renamed from: c, reason: collision with root package name */
    public String f426181c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f426182d;

    /* renamed from: e, reason: collision with root package name */
    public int f426183e = -1;

    public z(String str, boolean z16, a0 a0Var) {
        this.f426181c = str;
        this.f426182d = z16;
        this.f426180b = a0Var;
    }

    public yu0.b a(InputStream inputStream) throws IOException {
        HttpURLConnection httpURLConnection = this.f426179a;
        if (httpURLConnection != null) {
            httpURLConnection.getContentType();
        }
        HttpURLConnection httpURLConnection2 = this.f426179a;
        if (httpURLConnection2 != null) {
            httpURLConnection2.getContentLength();
        }
        a0 a0Var = this.f426180b;
        if (a0Var != null) {
            System.currentTimeMillis();
        }
        if (inputStream == null) {
            HttpURLConnection httpURLConnection3 = this.f426179a;
            inputStream = httpURLConnection3 != null ? httpURLConnection3.getInputStream() : null;
        }
        byte[] bArrD = com.tencent.mm.modelimage.loader.impr.f.d(inputStream, 0L, false);
        HttpURLConnection httpURLConnection4 = this.f426179a;
        yu0.b bVar = new yu0.b(bArrD, 2, httpURLConnection4 != null ? httpURLConnection4.getContentType() : null);
        HttpURLConnection httpURLConnection5 = this.f426179a;
        bVar.f439717f = httpURLConnection5 != null ? httpURLConnection5.getContentLength() : 0;
        if (a0Var != null) {
            System.currentTimeMillis();
        }
        return bVar;
    }

    public int b() {
        a0 a0Var = this.f426180b;
        if (a0Var != null) {
            int i16 = this.f426183e;
            b0 b0Var = (b0) a0Var;
            Integer numValueOf = Integer.valueOf(i16);
            boolean z16 = this.f426182d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImageHttpUrlConnectionListenerImpl", "BizImage download onRequest id: %s, imageType: %d, forceNormal: %b, url: %s", b0Var.f425900c, numValueOf, Boolean.valueOf(z16), b0Var.f425898a);
            b0Var.f425901d = i16;
            b0Var.f425902e = z16;
            b0Var.f425906i = System.currentTimeMillis();
            if (b0Var.f425903f) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.B(1111L, 0L, 1L);
                int i17 = b0Var.f425901d;
                if (i17 == 0) {
                    g0Var.B(1111L, 1L, 1L);
                } else if (i17 == 1) {
                    g0Var.B(1111L, 2L, 1L);
                } else if (i17 == 2) {
                    g0Var.B(1111L, 31L, 1L);
                }
                if (b0Var.f425902e) {
                    int i18 = b0Var.f425901d;
                    if (i18 == 0) {
                        g0Var.B(1111L, 14L, 1L);
                    } else if (i18 == 2) {
                        g0Var.B(1111L, 40L, 1L);
                    }
                }
            }
        }
        if (a0Var != null) {
            System.currentTimeMillis();
        }
        HttpURLConnection httpURLConnection = this.f426179a;
        int responseCode = httpURLConnection != null ? httpURLConnection.getResponseCode() : -1;
        if (a0Var != null) {
            System.currentTimeMillis();
        }
        return responseCode;
    }

    public HttpURLConnection c() throws NoSuchAlgorithmException, IOException {
        String str = this.f426181c;
        String strC = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        String str2 = this.f426181c;
        boolean z16 = this.f426182d;
        if (z16) {
            if (str2 != null) {
                x xVar = x.f426171a;
                Uri uri = Uri.parse(str2);
                kotlin.jvm.internal.o.f(uri, "parse(...)");
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                for (String str3 : queryParameterNames) {
                    if (!kotlin.jvm.internal.o.b(str3, "tp")) {
                        builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                    }
                }
                String strDecode = URLDecoder.decode(builderClearQuery.build().toString(), ProtocolPackage.ServerEncoding);
                kotlin.jvm.internal.o.f(strDecode, "decode(...)");
                strC = vj.c.c(strDecode, false);
            }
            this.f426181c = strC;
        }
        a0 a0Var = this.f426180b;
        if (a0Var != null) {
            String str4 = this.f426181c;
            b0 b0Var = (b0) a0Var;
            b0Var.f425899b = str2;
            b0Var.f425898a = str4;
            b0Var.f425905h = System.currentTimeMillis();
            x xVar2 = x.f426171a;
            if (b0Var.f425904g == 1) {
                com.tencent.mm.pluginsdk.model.g0.c(com.tencent.mm.pluginsdk.model.g0.f179011a, 3, b0Var.f425899b, 0L, 4, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImageHttpUrlConnectionListenerImpl", "BizImage download onStart id: %s", b0Var.f425900c);
        }
        if (z16 && a0Var != null) {
            b0 b0Var2 = (b0) a0Var;
            x xVar3 = x.f426171a;
            if (b0Var2.f425904g == 1) {
                com.tencent.mm.pluginsdk.model.g0 g0Var = com.tencent.mm.pluginsdk.model.g0.f179011a;
                String str5 = b0Var2.f425899b;
                if (!(str5 == null || str5.length() == 0)) {
                    g0Var.b(str5);
                    com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.pluginsdk.model.e0(str5, System.currentTimeMillis()));
                }
            }
        }
        if (a0Var != null) {
            System.currentTimeMillis();
        }
        URLConnection uRLConnectionOpenConnection = new URL(this.f426181c).openConnection();
        kotlin.jvm.internal.o.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        this.f426179a = httpURLConnection;
        httpURLConnection.setConnectTimeout(15000);
        HttpURLConnection httpURLConnection2 = this.f426179a;
        if (httpURLConnection2 != null) {
            httpURLConnection2.setReadTimeout(20000);
        }
        if (!z16 && vj.c.g(this.f426181c)) {
            this.f426183e = 1;
            HttpURLConnection httpURLConnection3 = this.f426179a;
            if (httpURLConnection3 != null) {
                httpURLConnection3.addRequestProperty("Accept", "image/wxpic");
            }
        } else if (vj.c.h(this.f426181c)) {
            this.f426183e = 2;
            HttpURLConnection httpURLConnection4 = this.f426179a;
            if (httpURLConnection4 != null) {
                httpURLConnection4.setRequestProperty("Referer", com.tencent.mm.modelimage.o2.a(lf.f366626g));
            }
        } else {
            this.f426183e = 0;
        }
        if (a0Var != null) {
            System.currentTimeMillis();
        }
        return this.f426179a;
    }

    public void d(int i16) {
        a0 a0Var = this.f426180b;
        if (a0Var != null) {
            b0 b0Var = (b0) a0Var;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizImageHttpUrlConnectionListenerImpl", "BizImage download onResultError id: %s, requestImageType: %d, responseCode: %d", b0Var.f425900c, Integer.valueOf(b0Var.f425901d), Integer.valueOf(i16));
            b0Var.f425907j = System.currentTimeMillis();
            if (b0Var.f425903f) {
                w wVar = w.f426165a;
                wVar.a(b0Var.f425901d, false);
                if (b0Var.f425902e) {
                    wVar.e(b0Var.f425901d, false);
                }
            }
            if (x.f426171a.b(b0Var.f425904g)) {
                com.tencent.mm.pluginsdk.model.g0.a(com.tencent.mm.pluginsdk.model.g0.f179011a, 3, b0Var.f425899b, 0L, 4, null);
            }
        }
    }

    public void e(yu0.b response) {
        kotlin.jvm.internal.o.g(response, "response");
        a0 a0Var = this.f426180b;
        if (a0Var != null) {
            b0 b0Var = (b0) a0Var;
            Long lValueOf = Long.valueOf(System.currentTimeMillis() - b0Var.f425905h);
            String str = b0Var.f425900c;
            String str2 = response.f439716e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImageHttpUrlConnectionListenerImpl", "BizImage download onResultSuccess id: %s, contentType: %s, cost: %d", str, str2, lValueOf);
            b0Var.f425907j = System.currentTimeMillis();
            if (b0Var.f425903f) {
                w wVar = w.f426165a;
                wVar.a(b0Var.f425901d, true);
                if (b0Var.f425901d == 1) {
                    int iC = x.f426171a.c(str2);
                    if (iC == 0) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 7L, 1L);
                    } else if (iC == 1) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 8L, 1L);
                    }
                }
                x xVar = x.f426171a;
                int iC2 = xVar.c(str2);
                if (iC2 == 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 17L, 1L);
                } else if (iC2 == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 19L, 1L);
                } else if (iC2 == 2) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 36L, 1L);
                }
                long j16 = b0Var.f425907j - b0Var.f425906i;
                if (j16 >= 0) {
                    int iC3 = xVar.c(str2);
                    if (iC3 == 0) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 18L, j16);
                    } else if (iC3 == 1) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 20L, j16);
                    } else if (iC3 == 2) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 37L, j16);
                    }
                }
                if (b0Var.f425902e && response.f439714c != null) {
                    wVar.e(b0Var.f425901d, true);
                }
            }
            if (x.f426171a.b(b0Var.f425904g)) {
                com.tencent.mm.pluginsdk.model.g0.a(com.tencent.mm.pluginsdk.model.g0.f179011a, 3, b0Var.f425899b, 0L, 4, null);
            }
        }
    }
}
