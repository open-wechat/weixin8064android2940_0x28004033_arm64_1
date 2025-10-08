package ba3;

import android.text.TextUtils;
import ca3.e;
import ca3.h;
import ca3.t;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import iv0.r;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes9.dex */
public class d implements Runnable {

    /* renamed from: e */
    public final r f13914e;

    /* renamed from: f */
    public final a f13915f;

    /* renamed from: g */
    public float f13916g;

    /* renamed from: i */
    public boolean f13918i;

    /* renamed from: q */
    public c f13923q;

    /* renamed from: d */
    public String f13913d = null;

    /* renamed from: h */
    public long f13917h = 307200;

    /* renamed from: m */
    public boolean f13919m = true;

    /* renamed from: n */
    public String f13920n = "";

    /* renamed from: o */
    public int f13921o = -1;

    /* renamed from: p */
    public int f13922p = 0;

    public d(r rVar, a aVar) {
        this.f13914e = rVar;
        this.f13915f = aVar;
        if (((aVar.f13904a > 0L ? 1 : (aVar.f13904a == 0L ? 0 : -1)) == 0 && (aVar.f13905b > 0L ? 1 : (aVar.f13905b == 0L ? 0 : -1)) == 0 && aVar.f13906c == 0) && ((aVar.f13907d > 0L ? 1 : (aVar.f13907d == 0L ? 0 : -1)) == 0 && (aVar.f13909f > 0L ? 1 : (aVar.f13909f == 0L ? 0 : -1)) == 0 && aVar.f13908e == 0)) {
            m2.e("MicroMsg.Music.MusicDownloadTask", "downloadInfo is invalid", null);
        } else {
            m2.j("MicroMsg.Music.MusicDownloadTask", "downloadInfo is valid", null);
        }
        this.f13918i = w4.y(a3.f181960a);
    }

    public final long[] a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.replace("bytes", "").trim().split("-");
            long jLongValue = Long.valueOf(strArrSplit[0]).longValue();
            String[] strArrSplit2 = strArrSplit[1].split("/");
            return new long[]{jLongValue, Long.valueOf(strArrSplit2[0]).longValue(), Long.valueOf(strArrSplit2[1]).longValue()};
        } catch (Exception unused) {
            return null;
        }
    }

    public final HttpURLConnection b(String str, Map map) throws IOException {
        boolean z16;
        if (!TextUtils.isEmpty(this.f13913d)) {
            m2.j("MicroMsg.Music.MusicDownloadTask", "use previous temp redirect URL to download , avoid to request source url and than redirect to 302 resp code", null);
            str = this.f13913d;
        }
        int i16 = 0;
        HttpURLConnection httpURLConnection = null;
        while (true) {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.getInputStream().close();
                } catch (Exception e16) {
                    m2.e("MicroMsg.Music.MusicDownloadTask", e16.getMessage(), null);
                }
                httpURLConnection.disconnect();
            }
            m2.j("MicroMsg.Music.MusicDownloadTask", "getUrlConnect, downloadUrl:%s", str);
            e eVarL = t.l();
            URL url = new URL(str);
            String host = url.getHost();
            if (eVarL == null || (url = eVarL.w(str)) == null || str.equalsIgnoreCase(url.toString())) {
                z16 = false;
            } else {
                m2.j("MicroMsg.Music.MusicDownloadTask", "getRedirectURL, srcUrl:%s", url.toString());
                z16 = true;
            }
            httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(25000);
            httpURLConnection.setInstanceFollowRedirects(false);
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            if (z16 && !TextUtils.isEmpty(host)) {
                httpURLConnection.setRequestProperty("Host", host);
                m2.j("MicroMsg.Music.MusicDownloadTask", "use host :%s", host);
            }
            int responseCode = httpURLConnection.getResponseCode();
            m2.j("MicroMsg.Music.MusicDownloadTask", "getUrlConnect response:%d, redirectCount:%d", Integer.valueOf(responseCode), Integer.valueOf(i16));
            if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307) {
                if (responseCode != 200 && responseCode != 206) {
                    this.f13913d = null;
                }
                return httpURLConnection;
            }
            f(responseCode);
            String requestMethod = httpURLConnection.getRequestMethod();
            if (responseCode == 307 && !requestMethod.equals("GET") && !requestMethod.equals("HEAD")) {
                return httpURLConnection;
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            if (headerField == null) {
                m2.e("MicroMsg.Music.MusicDownloadTask", "Invalid redirect,  response:%d", Integer.valueOf(responseCode));
                return httpURLConnection;
            }
            URL url2 = new URL(httpURLConnection.getURL(), headerField);
            m2.j("MicroMsg.Music.MusicDownloadTask", "location:%s", headerField);
            m2.j("MicroMsg.Music.MusicDownloadTask", "tempUrl:%s", url2.toString());
            if (!url2.getProtocol().equals("https") && !url2.getProtocol().equals("http")) {
                m2.e("MicroMsg.Music.MusicDownloadTask", "Unsupported protocol redirect,  response:%d", Integer.valueOf(responseCode));
                return httpURLConnection;
            }
            i16++;
            if (i16 > 5) {
                m2.e("MicroMsg.Music.MusicDownloadTask", "Too many redirects: " + i16, null);
                return httpURLConnection;
            }
            str = url2.toString();
            this.f13913d = str;
        }
    }

    public final void c(long j16) {
        boolean z16 = this.f13918i;
        r rVar = this.f13914e;
        a aVar = this.f13915f;
        if (z16) {
            aVar.f13907d = j16;
            aVar.f13908e = 1;
            aVar.f13909f = j16;
            y93.e.e(rVar.f272608e, aVar);
        } else {
            aVar.f13904a = j16;
            aVar.f13906c = 1;
            aVar.f13905b = j16;
            y93.e.e(rVar.f272608e, aVar);
        }
        x3.h(new b(this, 2));
    }

    public final void d(int i16) {
        this.f13913d = null;
        x3.h(new b(this, i16));
    }

    public final void e(long j16, long j17) {
        boolean z16 = this.f13918i;
        r rVar = this.f13914e;
        a aVar = this.f13915f;
        if (z16) {
            aVar.f13907d = j16;
            aVar.f13908e = 0;
            aVar.f13909f = j17;
            y93.e.e(rVar.f272608e, aVar);
        } else {
            aVar.f13904a = j16;
            aVar.f13906c = 0;
            aVar.f13905b = j17;
            y93.e.e(rVar.f272608e, aVar);
        }
        x3.h(new b(this, 3));
    }

    public final void f(int i16) {
        h hVar = (h) ka3.b.c(h.class);
        if (hVar != null) {
            ((ha3.e) hVar).f260262c.getClass();
            if (i16 == 300 || i16 == 301 || i16 == 302 || i16 == 303) {
                IDKey iDKey = new IDKey();
                iDKey.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
                iDKey.SetKey(15);
                iDKey.SetValue(1L);
                ArrayList arrayList = new ArrayList();
                arrayList.add(iDKey);
                g0.INSTANCE.j(arrayList, true, false);
            }
        }
    }

    public final void g(long j16, long j17) {
        boolean z16 = this.f13918i;
        a aVar = this.f13915f;
        if (z16) {
            aVar.f13907d = j16;
            aVar.f13909f = j17;
        } else {
            aVar.f13904a = j16;
            aVar.f13905b = j17;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 10 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 13 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 14 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 16 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 7 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 8 */
    @Override // java.lang.Runnable
    public void run() {
        /*
            Method dump skipped, instructions count: 5651
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ba3.d.run():void");
    }
}
