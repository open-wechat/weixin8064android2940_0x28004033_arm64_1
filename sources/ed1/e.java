package ed1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import kotlin.jvm.internal.i;
import wk5.h0;

/* loaded from: classes8.dex */
public final class e extends FilterInputStream {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f220495e = 0;

    /* renamed from: d, reason: collision with root package name */
    public final a f220496d;

    public e(a aVar, InputStream inputStream, i iVar) {
        super(inputStream);
        this.f220496d = aVar;
    }

    public final String a() {
        HttpURLConnection httpURLConnection = this.f220496d.f220491a.f260033i;
        String headerField = httpURLConnection != null ? httpURLConnection.getHeaderField("Content-Type") : null;
        m2.j("MicroMsg.AppBrand.FinalUrlAccessibleHttpDataSource", "getContentType, contentType: " + headerField, null);
        return headerField;
    }

    public final String b() {
        URL url;
        HttpURLConnection httpURLConnection = this.f220496d.f220491a.f260033i;
        String string = (httpURLConnection == null || (url = httpURLConnection.getURL()) == null) ? null : url.toString();
        m2.j("MicroMsg.AppBrand.FinalUrlAccessibleHttpDataSource", "getFinalUrl, finalUrl: " + string, null);
        return string;
    }

    public final Long c() {
        HttpURLConnection httpURLConnection = this.f220496d.f220491a.f260033i;
        String headerField = httpURLConnection != null ? httpURLConnection.getHeaderField("Content-Range") : null;
        m2.j("MicroMsg.AppBrand.FinalUrlAccessibleHttpDataSource", "getTotalContentLength, contentRange: " + headerField, null);
        if (headerField == null) {
            return null;
        }
        Matcher matcher = o71.c.f317008a.matcher(headerField);
        if (!matcher.matches() || 3 != matcher.groupCount()) {
            return null;
        }
        String strGroup = matcher.group(3);
        Long lH = strGroup != null ? h0.h(strGroup) : null;
        m2.j("MicroMsg.AppBrand.FinalUrlAccessibleHttpDataSource", "getTotalContentLength, totalContentLength: " + lH, null);
        return lH;
    }

    public final String f() {
        HttpURLConnection httpURLConnection = this.f220496d.f220491a.f260033i;
        String headerField = httpURLConnection != null ? httpURLConnection.getHeaderField("Transfer-Encoding") : null;
        m2.j("MicroMsg.AppBrand.FinalUrlAccessibleHttpDataSource", "getTransferEncoding, transferEncoding: " + headerField, null);
        return headerField;
    }
}
