package x;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes11.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f418596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f418597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f418598f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f418599g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f418600h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f418601i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f418602m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f418603n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f418604o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f418605p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f418606q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f418607r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f418608s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f418609t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f418610u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f418611v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f418612w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ String f418613x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ String f418614y;

    public a(String str, String str2, String str3, String str4, String str5, String str6, long j16, String str7, long j17, long j18, String str8, String str9, long j19, long j26, int i16, boolean z16, int i17, String str10, String str11) {
        this.f418596d = str;
        this.f418597e = str2;
        this.f418598f = str3;
        this.f418599g = str4;
        this.f418600h = str5;
        this.f418601i = str6;
        this.f418602m = j16;
        this.f418603n = str7;
        this.f418604o = j17;
        this.f418605p = j18;
        this.f418606q = str8;
        this.f418607r = str9;
        this.f418608s = j19;
        this.f418609t = j26;
        this.f418610u = i16;
        this.f418611v = z16;
        this.f418612w = i17;
        this.f418613x = str10;
        this.f418614y = str11;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            URL url = new URL("https://h.trace.qq.com/kv?attaid=0f500064192&token=4725229671&carrier=" + this.f418596d + "&networkType=" + this.f418597e + "&dnsId=" + this.f418598f + "&appId=" + this.f418599g + "&encryptType=" + this.f418600h + "&eventName=" + this.f418601i + "&eventTime=" + this.f418602m + "&dnsIp=" + this.f418603n + "&sdkVersion=4.9.0a&deviceName=" + b.f418615a + "&systemName=Android&systemVersion=" + b.f418616b + "&spend=" + this.f418604o + "&ldns_spend=" + this.f418605p + "&req_dn=" + this.f418606q + "&req_type=" + this.f418607r + "&req_timeout=" + this.f418608s + "&req_query=&req_ttl=0&errorCode=" + this.f418609t + "&statusCode=" + this.f418610u + "&sessionId=" + b.f418617c + "&isCache=" + (this.f418611v ? 1 : 0) + "&count=" + this.f418612w + "&ldns=" + this.f418613x + "&hdns=" + this.f418614y + "&_dc=" + Math.random());
            StringBuilder sb6 = new StringBuilder("\u5f00\u59cbAtta\u4e0a\u62a5\uff1a");
            sb6.append(url);
            g.b.b(sb6.toString(), new Object[0]);
            httpURLConnection = (HttpURLConnection) url.openConnection();
        } catch (IOException unused) {
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(2000);
            httpURLConnection.setReadTimeout(2000);
            httpURLConnection.connect();
            httpURLConnection.disconnect();
            g.b.b("Atta\u4e0a\u62a5\u5173\u95ed", new Object[0]);
        } catch (IOException unused2) {
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
                g.b.b("Atta\u4e0a\u62a5\u5173\u95ed", new Object[0]);
            }
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
                g.b.b("Atta\u4e0a\u62a5\u5173\u95ed", new Object[0]);
            }
            throw th;
        }
    }
}
