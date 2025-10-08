package o71;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;

/* loaded from: classes8.dex */
public final class a extends h9.s {

    /* renamed from: u, reason: collision with root package name */
    public static final AtomicReference f316998u = new AtomicReference();

    /* renamed from: r, reason: collision with root package name */
    public final String f316999r;

    /* renamed from: s, reason: collision with root package name */
    public long f317000s;

    /* renamed from: t, reason: collision with root package name */
    public long f317001t;

    public a(String str, j9.r rVar, h9.m0 m0Var, int i16, int i17, boolean z16, h9.a0 a0Var) {
        super(str, rVar, m0Var, i16, i17, z16, a0Var);
        this.f316999r = "MicroMsg.AppBrand.ByteRangeFixHttpDataSource#" + hashCode();
    }

    @Override // h9.s, h9.k
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        HttpURLConnection httpURLConnection = this.f260033i;
        InputStream inputStream = httpURLConnection != null ? httpURLConnection.getInputStream() : null;
        String str = this.f316999r;
        if (inputStream == null) {
            m2.s(str, "skipInternal, inputStream is null", null);
        } else if (this.f317001t != this.f317000s) {
            AtomicReference atomicReference = f316998u;
            byte[] bArr2 = (byte[]) atomicReference.getAndSet(null);
            if (bArr2 == null) {
                bArr2 = new byte[4096];
            }
            while (true) {
                long j16 = this.f317001t;
                long j17 = this.f317000s;
                if (j16 == j17) {
                    atomicReference.set(bArr2);
                    m2.j(str, "skipInternal, skip done", null);
                    break;
                }
                long j18 = j17 - j16;
                long length = bArr2.length;
                if (j18 > length) {
                    j18 = length;
                }
                int i18 = inputStream.read(bArr2, 0, (int) j18);
                if (Thread.interrupted()) {
                    throw new InterruptedIOException();
                }
                if (-1 == i18) {
                    throw new EOFException();
                }
                this.f317001t += i18;
            }
        }
        return super.a(bArr, i16, i17);
    }

    @Override // h9.s, h9.k
    public long b(h9.n nVar) throws IOException, NumberFormatException {
        Long lH;
        Long lH2;
        Long lH3;
        long jB = super.b(nVar);
        StringBuilder sb6 = new StringBuilder("calculateBytesToSkip, startReadPos: ");
        long j16 = nVar.f259993d;
        sb6.append(j16);
        String string = sb6.toString();
        String str = this.f316999r;
        m2.j(str, string, null);
        HttpURLConnection httpURLConnection = this.f260033i;
        if (httpURLConnection == null) {
            m2.s(str, "calculateBytesToSkip, connection is null", null);
        } else {
            int responseCode = httpURLConnection.getResponseCode();
            m2.j(str, "calculateBytesToSkip, responseCode: " + responseCode, null);
            if (206 == responseCode) {
                String headerField = httpURLConnection.getHeaderField("Content-Range");
                if (headerField == null) {
                    m2.j(str, "calculateBytesToSkip, contentRange is null", null);
                } else {
                    m2.j(str, "calculateBytesToSkip, contentRange: ".concat(headerField), null);
                    Matcher matcher = c.f317008a.matcher(headerField);
                    if (matcher.matches() && 3 == matcher.groupCount()) {
                        String strGroup = matcher.group(1);
                        long jLongValue = (strGroup == null || (lH3 = wk5.h0.h(strGroup)) == null) ? 0L : lH3.longValue();
                        String strGroup2 = matcher.group(2);
                        long jLongValue2 = (strGroup2 == null || (lH2 = wk5.h0.h(strGroup2)) == null) ? 0L : lH2.longValue();
                        String strGroup3 = matcher.group(3);
                        m2.j(str, "calculateBytesToSkip, startPos: " + jLongValue + ", endPos: " + jLongValue2 + ", totalCount: " + ((strGroup3 == null || (lH = wk5.h0.h(strGroup3)) == null) ? 0L : lH.longValue()), null);
                        if (jLongValue <= j16 && j16 <= jLongValue2) {
                            this.f317000s = j16 - jLongValue;
                            m2.j(str, "calculateBytesToSkip, bytesToSkip: " + this.f317000s, null);
                        }
                    }
                }
            }
        }
        return jB;
    }
}
