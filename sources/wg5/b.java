package wg5;

import com.tencent.mapsdk.internal.rv;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.TrustManager;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f391936a = null;

    /* renamed from: b, reason: collision with root package name */
    public InputStream f391937b = null;

    /* renamed from: c, reason: collision with root package name */
    public final c f391938c;

    /* renamed from: d, reason: collision with root package name */
    public final String f391939d;

    public b(c cVar, String str) {
        this.f391938c = null;
        this.f391938c = cVar;
        this.f391939d = str;
    }

    public final int a() throws IOException {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        int i16 = 1;
        c cVar = this.f391938c;
        try {
            if (cVar == null) {
                return 1;
            }
            try {
                try {
                    try {
                        try {
                            try {
                                URL urlA = cVar.a();
                                if ("https".equals(urlA.getProtocol().toLowerCase())) {
                                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) urlA.openConnection();
                                    String str = this.f391939d;
                                    try {
                                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                                        sSLContext.init(null, new TrustManager[]{new a(str)}, null);
                                        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                                        httpURLConnection = httpsURLConnection;
                                    } catch (Exception e16) {
                                        throw new IOException(e16.getMessage());
                                    }
                                } else {
                                    httpURLConnection = (HttpURLConnection) urlA.openConnection();
                                }
                                cVar.getClass();
                                httpURLConnection.setRequestMethod("POST");
                                httpURLConnection.setReadTimeout(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
                                httpURLConnection.setConnectTimeout(30000);
                                httpURLConnection.setInstanceFollowRedirects(true);
                                httpURLConnection.setUseCaches(false);
                                cVar.getClass();
                                cVar.getClass();
                                httpURLConnection.setDoOutput(true);
                                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), rv.f32703b);
                                outputStreamWriter.write(cVar.f391941b);
                                outputStreamWriter.flush();
                                outputStreamWriter.close();
                                httpURLConnection.connect();
                                if (httpURLConnection.getResponseCode() == 200) {
                                    InputStream inputStream2 = httpURLConnection.getInputStream();
                                    this.f391937b = inputStream2;
                                    if (inputStream2 != null) {
                                        this.f391936a = xg5.b.d(inputStream2, rv.f32703b);
                                        i16 = 0;
                                    }
                                } else if (httpURLConnection.getResponseCode() == 401) {
                                    i16 = 8;
                                } else {
                                    httpURLConnection.getResponseCode();
                                }
                                inputStream = this.f391937b;
                                if (inputStream == null) {
                                    return i16;
                                }
                            } catch (IllegalStateException unused) {
                                inputStream = this.f391937b;
                                if (inputStream == null) {
                                    return 1;
                                }
                            } catch (SSLHandshakeException unused2) {
                                InputStream inputStream3 = this.f391937b;
                                if (inputStream3 != null) {
                                    inputStream3.close();
                                }
                                return 4;
                            }
                        } catch (IOException unused3) {
                            inputStream = this.f391937b;
                            if (inputStream == null) {
                                return 1;
                            }
                        }
                    } catch (Exception unused4) {
                        inputStream = this.f391937b;
                        if (inputStream == null) {
                            return 1;
                        }
                    }
                    inputStream.close();
                    return i16;
                } catch (Exception unused5) {
                    return 4;
                }
            } finally {
                try {
                    InputStream inputStream4 = this.f391937b;
                    if (inputStream4 != null) {
                        inputStream4.close();
                    }
                } catch (Exception unused6) {
                }
            }
        } catch (Exception unused7) {
            return 1;
        }
    }
}
