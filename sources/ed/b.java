package ed;

import android.text.TextUtils;
import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes8.dex */
public class b extends h {

    /* renamed from: a, reason: collision with root package name */
    public int f220477a;

    /* renamed from: b, reason: collision with root package name */
    public int f220478b;

    /* renamed from: c, reason: collision with root package name */
    public final String f220479c;

    /* renamed from: d, reason: collision with root package name */
    public final f f220480d;

    public b(f fVar) {
        ia1.a aVar;
        ia1.a aVar2;
        ia1.a aVar3;
        super(fVar);
        this.f220477a = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        this.f220478b = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        this.f220480d = fVar;
        dd.e eVar = (dd.e) fVar;
        AppBrandRuntime appBrandRuntime = (AppBrandRuntime) eVar.f210127a.get();
        int i16 = 0;
        int i17 = (appBrandRuntime == null || (aVar = (ia1.a) appBrandRuntime.b(ia1.a.class)) == null) ? 0 : aVar.f268699i;
        WeakReference weakReference = eVar.f210127a;
        AppBrandRuntime appBrandRuntime2 = (AppBrandRuntime) weakReference.get();
        if (appBrandRuntime2 != null && (aVar3 = (ia1.a) appBrandRuntime2.b(ia1.a.class)) != null) {
            i16 = aVar3.f268699i;
        }
        if (i17 > 0 && i16 > 0) {
            this.f220477a = i17;
            this.f220478b = i16;
            m2.j("AppBrandImageHttpFetcher", "Http Timeout Set: connection[%d] read[%d]", Integer.valueOf(i17), Integer.valueOf(i16));
        }
        AppBrandRuntime appBrandRuntime3 = (AppBrandRuntime) weakReference.get();
        this.f220479c = (appBrandRuntime3 == null || (aVar2 = (ia1.a) appBrandRuntime3.b(ia1.a.class)) == null) ? "" : aVar2.B;
    }

    @Override // x7.c
    public String a() {
        return "http";
    }

    @Override // x7.c
    public boolean accept(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        return str.startsWith("http://") || str.startsWith("https://");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    @Override // x7.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public x7.b b(java.lang.Object r9, com.github.henryye.nativeiv.ImageDecodeConfig r10) {
        /*
            r8 = this;
            java.lang.String r0 = "AppBrandImageHttpFetcher"
            x7.b r1 = new x7.b
            r1.<init>()
            com.github.henryye.nativeiv.ImageDecodeConfig$ReferrerPolicy r2 = r10.mReferrerPolicy
            ed.f r3 = r8.f220480d
            dd.e r3 = (dd.e) r3
            java.lang.ref.WeakReference r3 = r3.f210127a
            java.lang.Object r3 = r3.get()
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r3 = (com.tencent.mm.plugin.appbrand.AppBrandRuntime) r3
            r4 = 0
            if (r3 == 0) goto L6d
            java.lang.Class<o61.a> r5 = o61.a.class
            uc.b r5 = uc.f.a(r5)
            o61.a r5 = (o61.a) r5
            if (r5 == 0) goto L66
            com.github.henryye.nativeiv.ImageDecodeConfig$ReferrerPolicy r6 = com.github.henryye.nativeiv.ImageDecodeConfig.ReferrerPolicy.NOT_SET
            if (r2 != r6) goto L42
            com.tencent.mm.plugin.appbrand.t8 r2 = r3.g0()
            r7 = r5
            com.tencent.mm.plugin.appbrand.utils.e5 r7 = (com.tencent.mm.plugin.appbrand.utils.e5) r7
            o61.c r2 = r7.b(r2)
            if (r2 != 0) goto L35
        L33:
            r2 = r6
            goto L42
        L35:
            o61.c r7 = o61.c.f316799e
            if (r2 != r7) goto L3c
            com.github.henryye.nativeiv.ImageDecodeConfig$ReferrerPolicy r2 = com.github.henryye.nativeiv.ImageDecodeConfig.ReferrerPolicy.NO_REFERRER
            goto L42
        L3c:
            o61.c r7 = o61.c.f316798d
            if (r2 != r7) goto L33
            com.github.henryye.nativeiv.ImageDecodeConfig$ReferrerPolicy r2 = com.github.henryye.nativeiv.ImageDecodeConfig.ReferrerPolicy.ORIGIN
        L42:
            if (r2 != r6) goto L57
            o61.c r2 = com.tencent.mm.plugin.appbrand.utils.e5.f85195e
            if (r2 != 0) goto L49
            goto L56
        L49:
            o61.c r7 = o61.c.f316799e
            if (r2 != r7) goto L50
            com.github.henryye.nativeiv.ImageDecodeConfig$ReferrerPolicy r6 = com.github.henryye.nativeiv.ImageDecodeConfig.ReferrerPolicy.NO_REFERRER
            goto L56
        L50:
            o61.c r7 = o61.c.f316798d
            if (r2 != r7) goto L56
            com.github.henryye.nativeiv.ImageDecodeConfig$ReferrerPolicy r6 = com.github.henryye.nativeiv.ImageDecodeConfig.ReferrerPolicy.ORIGIN
        L56:
            r2 = r6
        L57:
            com.github.henryye.nativeiv.ImageDecodeConfig$ReferrerPolicy r6 = com.github.henryye.nativeiv.ImageDecodeConfig.ReferrerPolicy.ORIGIN
            if (r2 != r6) goto L6d
            com.tencent.mm.plugin.appbrand.t8 r2 = r3.g0()
            com.tencent.mm.plugin.appbrand.utils.e5 r5 = (com.tencent.mm.plugin.appbrand.utils.e5) r5
            java.lang.String r2 = r5.e(r2)
            goto L6e
        L66:
            java.lang.String r2 = "MicroMsg.ImageFetcherConfigImp"
            java.lang.String r3 = "referrer helper is null"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r3, r4)
        L6d:
            r2 = r4
        L6e:
            r3 = r9
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L8a java.net.SocketTimeoutException -> Lb0
            java.net.HttpURLConnection r10 = r8.c(r3, r2, r10, r1)     // Catch: java.lang.Exception -> L8a java.net.SocketTimeoutException -> Lb0
            if (r10 == 0) goto Ld5
            java.lang.String r2 = r1.f421182b     // Catch: java.lang.Exception -> L8a java.net.SocketTimeoutException -> Lb0
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L8a java.net.SocketTimeoutException -> Lb0
            if (r2 == 0) goto Ld5
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: java.lang.Exception -> L8a java.net.SocketTimeoutException -> Lb0
            java.io.InputStream r10 = r10.getInputStream()     // Catch: java.lang.Exception -> L8a java.net.SocketTimeoutException -> Lb0
            r2.<init>(r10)     // Catch: java.lang.Exception -> L8a java.net.SocketTimeoutException -> Lb0
            r4 = r2
            goto Ld5
        L8a:
            r10 = move-exception
            java.lang.String r2 = r10.toString()
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r2}
            java.lang.String r2 = "fetch error. path = [%s], error = [%s]"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r9)
            android.content.Context r9 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0 = 2131756427(0x7f10058b, float:1.9143761E38)
            java.lang.String r9 = r9.getString(r0)
            java.lang.String r10 = r10.toString()
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r9 = java.lang.String.format(r9, r10)
            r1.f421182b = r9
            goto Ld5
        Lb0:
            r10 = move-exception
            int r2 = r8.f220477a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r8.f220478b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r10 = r10.toString()
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r2, r3, r10}
            java.lang.String r10 = "ImageFetch Timeout! path[%s] connectionTimeout[%d] readTimeout[%d] error[%s]"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r10, r9)
            android.content.Context r9 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r10 = 2131756429(0x7f10058d, float:1.9143765E38)
            java.lang.String r9 = r9.getString(r10)
            r1.f421182b = r9
        Ld5:
            r1.f421181a = r4
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ed.b.b(java.lang.Object, com.github.henryye.nativeiv.ImageDecodeConfig):x7.b");
    }

    public final HttpURLConnection c(String str, String str2, ImageDecodeConfig imageDecodeConfig, x7.b bVar) throws IOException {
        int i16 = 0;
        while (true) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            if (imageDecodeConfig != null && !TextUtils.isEmpty(str2)) {
                httpURLConnection.addRequestProperty("Referer", str2);
            }
            httpURLConnection.setRequestProperty("User-Agent", this.f220479c);
            httpURLConnection.setReadTimeout(this.f220478b);
            httpURLConnection.setConnectTimeout(this.f220477a);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 301 && responseCode != 302) {
                if (responseCode < 200 || responseCode >= 300) {
                    bVar.f421182b = String.format(a3.f181960a.getString(R.string.a18), Integer.valueOf(responseCode));
                }
                return httpURLConnection;
            }
            String headerField = httpURLConnection.getHeaderField(oa.b.LOCATION);
            m2.j("AppBrandImageHttpFetcher", "redirect from[%s] to[%s]", str, headerField);
            httpURLConnection.disconnect();
            if (headerField == null) {
                return null;
            }
            int i17 = i16 + 1;
            if (i16 >= 3) {
                m2.e("AppBrandImageHttpFetcher", "too much redirection!", null);
                bVar.f421182b = a3.f181960a.getString(R.string.a1_);
                return null;
            }
            i16 = i17;
            str = headerField;
        }
    }
}
