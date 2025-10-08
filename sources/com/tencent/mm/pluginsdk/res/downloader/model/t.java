package com.tencent.mm.pluginsdk.res.downloader.model;

import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import com.tencent.mm.plugin.appbrand.appcache.j8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;

/* loaded from: classes8.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final Class[] f179410a = {InterruptedException.class};

    /* renamed from: b, reason: collision with root package name */
    public static final Class[] f179411b = {UnknownHostException.class, IllegalArgumentException.class, MalformedURLException.class, IOException.class, FileNotFoundException.class, tp4.a.class, tp4.d.class, tp4.g.class};

    /* renamed from: c, reason: collision with root package name */
    public static final Class[] f179412c = {SocketException.class, SocketTimeoutException.class};

    public final void a(i iVar, HttpURLConnection httpURLConnection) throws ProtocolException {
        Set<String> setKeySet;
        x xVar = (x) iVar;
        xVar.f();
        Map map = ((u) xVar.c()).f179419g;
        LinkedList<f> linkedList = null;
        Map mapUnmodifiableMap = ((HashMap) map).size() == 0 ? null : Collections.unmodifiableMap(map);
        if (mapUnmodifiableMap != null && mapUnmodifiableMap.size() != 0 && (setKeySet = mapUnmodifiableMap.keySet()) != null && setKeySet.size() != 0) {
            linkedList = new LinkedList();
            for (String str : setKeySet) {
                String str2 = (String) mapUnmodifiableMap.get(str);
                if (!x8.K0(str2)) {
                    linkedList.add(new f(str, str2));
                }
            }
        }
        if (linkedList != null && linkedList.size() > 0) {
            for (f fVar : linkedList) {
                httpURLConnection.addRequestProperty(fVar.f179374a, fVar.f179375b);
            }
        }
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setDoOutput(false);
        httpURLConnection.setConnectTimeout(((u) xVar.c()).f179420h);
        httpURLConnection.setReadTimeout(((u) xVar.c()).f179421i);
        httpURLConnection.setUseCaches(false);
        if (xVar instanceof j8) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        } else {
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        }
        String property = System.getProperty("http.agent");
        if (!x8.K0(property)) {
            httpURLConnection.setRequestProperty("User-agent", property);
        }
        httpURLConnection.setInstanceFollowRedirects(true);
    }

    public final void b(i iVar, HttpsURLConnection httpsURLConnection) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext;
        try {
            sSLContext = SSLContext.getInstance("TLSv1.2");
        } catch (Exception unused) {
            sSLContext = null;
        }
        if (sSLContext == null) {
            try {
                sSLContext = SSLContext.getInstance("TLSv1");
            } catch (Exception unused2) {
                sSLContext = null;
            }
            if (sSLContext == null) {
                try {
                    sSLContext = SSLContext.getDefault();
                } catch (Exception unused3) {
                }
            }
        }
        if (sSLContext != null) {
            try {
                sSLContext.init(null, null, new SecureRandom());
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                return;
            } catch (Exception unused4) {
            }
        }
        httpsURLConnection.setSSLSocketFactory(SSLCertificateSocketFactory.getDefault(((u) ((x) iVar).c()).f179422j, new SSLSessionCache(a3.f181960a)));
    }

    public final boolean c(i iVar, HttpURLConnection httpURLConnection) {
        x xVar = (x) iVar;
        long jF = up4.a.f(xVar.e());
        m2.j("MicroMsg.ResDownloader.NetworkPerformer", "%s: RangeOffset = %d", xVar.f(), Long.valueOf(jF));
        if (jF == 0) {
            return false;
        }
        httpURLConnection.addRequestProperty("Range", "bytes=" + jF + "-");
        return true;
    }

    public final void d() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException(Thread.currentThread().getName() + " has interrupted by someone!");
        }
    }

    public final OutputStream e(String str, String str2, boolean z16) throws FileNotFoundException {
        if (x8.K0(str)) {
            throw new FileNotFoundException(String.format("%s filePath is null or nil", str2));
        }
        return new BufferedOutputStream(w6.L(str, z16));
    }

    public final v f(i iVar, Exception exc) {
        if (exc instanceof ProtocolException) {
            x xVar = (x) iVar;
            m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: Protocol not support, the protocol: %s", xVar.f(), "GET");
            return h(xVar, exc);
        }
        if (exc instanceof tp4.b) {
            x xVar2 = (x) iVar;
            m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: %s [%s]", xVar2.f(), exc.getClass().getSimpleName(), exc.getMessage());
            up4.a.a(xVar2.e());
            return null;
        }
        if (f179410a[0].equals(exc.getClass())) {
            x xVar3 = (x) iVar;
            m2.j("MicroMsg.ResDownloader.NetworkPerformer", "%s: download canceled, caused by %s", xVar3.f(), exc);
            return new v(xVar3, exc, -1, 4);
        }
        Class[] clsArr = f179412c;
        for (int i16 = 0; i16 < 2; i16++) {
            if (clsArr[i16].equals(exc.getClass())) {
                return null;
            }
        }
        Class[] clsArr2 = f179411b;
        for (int i17 = 0; i17 < 8 && !clsArr2[i17].equals(exc.getClass()); i17++) {
        }
        return h(iVar, exc);
    }

    public final boolean g(HttpURLConnection httpURLConnection) {
        if ("bytes".equals(httpURLConnection.getHeaderField("Accept-Ranges"))) {
            return true;
        }
        String headerField = httpURLConnection.getHeaderField("Content-Range");
        return headerField != null && headerField.startsWith("bytes");
    }

    public final v h(i iVar, Exception exc) {
        int i16;
        if (exc instanceof tp4.f) {
            tp4.f fVar = (tp4.f) exc;
            i16 = fVar.f366502d;
            exc = fVar.f366503e;
        } else {
            i16 = -1;
        }
        x xVar = (x) iVar;
        m2.j("MicroMsg.ResDownloader.NetworkPerformer", "%s: download failed, caused by %s", xVar.f(), exc);
        return new v(xVar, exc, i16, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.pluginsdk.res.downloader.model.v i(com.tencent.mm.pluginsdk.res.downloader.model.i r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.model.t.i(com.tencent.mm.pluginsdk.res.downloader.model.i):com.tencent.mm.pluginsdk.res.downloader.model.v");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Class, java.lang.Class<rw.s>] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15, types: [qw.o] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final v j(i iVar, HttpURLConnection httpURLConnection, boolean z16) throws Throwable {
        Throwable th6;
        OutputStream outputStream;
        FilterInputStream filterInputStream;
        Class cls;
        SSLHandshakeException sSLHandshakeException;
        UnknownHostException unknownHostException;
        SocketTimeoutException socketTimeoutException;
        SocketException socketException;
        InterruptedException interruptedException;
        IOException iOException;
        int i16;
        Class cls2;
        Class cls3;
        int i17;
        FilterInputStream filterInputStream2;
        InterruptedException interruptedException2;
        int i18;
        UnknownHostException unknownHostException2;
        SocketTimeoutException socketTimeoutException2;
        Class cls4;
        Class cls5;
        v vVar;
        int i19;
        ?? r26 = rw.s.class;
        x xVar = (x) iVar;
        m2.j("MicroMsg.ResDownloader.NetworkPerformer", "%s: step4, start to read response", xVar.f());
        int i26 = -1;
        try {
            try {
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    try {
                        int contentLength = httpURLConnection.getContentLength();
                        String contentEncoding = httpURLConnection.getContentEncoding();
                        String contentType = httpURLConnection.getContentType();
                        boolean zG = g(httpURLConnection);
                        m2.j("MicroMsg.ResDownloader.NetworkPerformer", "%s: received status code = %d, content-length = %d, content-encoding = %s, content-type = %s, isSupportRange = %b, \nresponseHeaders = %s", xVar.f(), Integer.valueOf(responseCode), Integer.valueOf(contentLength), contentEncoding, contentType, Boolean.valueOf(zG), up4.b.a(httpURLConnection.getHeaderFields()));
                        long jF = up4.a.f(xVar.e());
                        if (contentLength == 0 && 206 == responseCode && jF > 0) {
                            try {
                                m2.j("MicroMsg.ResDownloader.NetworkPerformer", "%s: file exists, return", xVar.f());
                                i19 = responseCode;
                                try {
                                    v vVar2 = new v(xVar, 2, jF, contentType);
                                    ((qw.o) ((rw.s) bv4.n0.c(r26))).aa(-1, 0);
                                    return vVar2;
                                } catch (IOException e16) {
                                    e = e16;
                                    iOException = e;
                                    i16 = -1;
                                    outputStream = null;
                                    i26 = i19;
                                    filterInputStream = null;
                                    cls3 = r26;
                                    up4.a.h(filterInputStream);
                                    m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: HttpUrlConnection getInputStream failed! %s", xVar.f(), iOException);
                                    throw new tp4.f(i26, iOException);
                                }
                            } catch (IOException e17) {
                                e = e17;
                                i19 = responseCode;
                            }
                        } else {
                            if (301 != responseCode) {
                            }
                            try {
                                if (contentLength == 0) {
                                    throw new tp4.g();
                                }
                                try {
                                    if (!xVar.d() && contentLength < 0) {
                                        throw new SocketException();
                                    }
                                    if (contentLength > 0 && !xVar.b(contentLength)) {
                                        throw new tp4.a();
                                    }
                                    if (416 == responseCode) {
                                        throw new tp4.b(contentLength, jF);
                                    }
                                    FilterInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                                    try {
                                        try {
                                            if (!x8.K0(contentEncoding)) {
                                                try {
                                                    if (contentEncoding.equalsIgnoreCase("gzip")) {
                                                        bufferedInputStream = new GZIPInputStream(bufferedInputStream);
                                                    }
                                                } catch (IOException e18) {
                                                    iOException = e18;
                                                    filterInputStream = bufferedInputStream;
                                                    i16 = -1;
                                                    outputStream = null;
                                                    i26 = responseCode;
                                                    cls3 = r26;
                                                    up4.a.h(filterInputStream);
                                                    m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: HttpUrlConnection getInputStream failed! %s", xVar.f(), iOException);
                                                    throw new tp4.f(i26, iOException);
                                                }
                                            }
                                            try {
                                                OutputStream outputStreamE = e(xVar.e(), xVar.f(), z16 && zG);
                                                try {
                                                    m2.j("MicroMsg.ResDownloader.NetworkPerformer", "%s: append = %b, isSupportRange = %s", xVar.f(), Boolean.valueOf(z16), Boolean.valueOf(zG));
                                                    byte[] bArr = new byte[16384];
                                                    i16 = 0;
                                                    while (true) {
                                                        try {
                                                            int i27 = bufferedInputStream.read(bArr, 0, 16384);
                                                            if (i27 == -1) {
                                                                break;
                                                            }
                                                            try {
                                                                outputStreamE.write(bArr, 0, i27);
                                                                i16 += i27;
                                                                d();
                                                            } catch (InterruptedException e19) {
                                                                throw e19;
                                                            } catch (SocketException e26) {
                                                                socketException = e26;
                                                                m2.d("MicroMsg.ResDownloader.NetworkPerformer", xVar.f() + ": " + socketException.getMessage());
                                                                throw socketException;
                                                            } catch (SocketTimeoutException e27) {
                                                                throw e27;
                                                            } catch (UnknownHostException e28) {
                                                                throw e28;
                                                            } catch (SSLHandshakeException e29) {
                                                                sSLHandshakeException = e29;
                                                                m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: HttpUrlConnection SSLHandshakeException!", xVar.f());
                                                                m2.n("MicroMsg.ResDownloader.NetworkPerformer", sSLHandshakeException, "", new Object[0]);
                                                                throw sSLHandshakeException;
                                                            } catch (IOException e36) {
                                                                iOException = e36;
                                                                filterInputStream = bufferedInputStream;
                                                                outputStream = outputStreamE;
                                                                i26 = responseCode;
                                                                cls3 = r26;
                                                                up4.a.h(filterInputStream);
                                                                m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: HttpUrlConnection getInputStream failed! %s", xVar.f(), iOException);
                                                                throw new tp4.f(i26, iOException);
                                                            } catch (Throwable th7) {
                                                                th6 = th7;
                                                                filterInputStream = bufferedInputStream;
                                                                outputStream = outputStreamE;
                                                                cls2 = r26;
                                                                i26 = i16;
                                                                cls = cls2;
                                                                up4.a.h(filterInputStream);
                                                                up4.a.h(outputStream);
                                                                ((qw.o) ((rw.s) bv4.n0.c(cls))).aa(i26, 0);
                                                                throw th6;
                                                            }
                                                        } catch (SocketException e37) {
                                                            e = e37;
                                                            filterInputStream2 = bufferedInputStream;
                                                        } catch (SocketTimeoutException e38) {
                                                            e = e38;
                                                            filterInputStream2 = bufferedInputStream;
                                                        } catch (UnknownHostException e39) {
                                                            e = e39;
                                                            filterInputStream2 = bufferedInputStream;
                                                        } catch (IOException e46) {
                                                            e = e46;
                                                            filterInputStream2 = bufferedInputStream;
                                                            outputStream = outputStreamE;
                                                            i18 = responseCode;
                                                        } catch (InterruptedException e47) {
                                                            e = e47;
                                                            filterInputStream2 = bufferedInputStream;
                                                        } catch (SSLHandshakeException e48) {
                                                            e = e48;
                                                            filterInputStream2 = bufferedInputStream;
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            filterInputStream2 = bufferedInputStream;
                                                            outputStream = outputStreamE;
                                                        }
                                                    }
                                                    m2.j("MicroMsg.ResDownloader.NetworkPerformer", "%s: read count = %d", xVar.f(), Integer.valueOf(i16));
                                                    outputStreamE.flush();
                                                    m2.j("MicroMsg.ResDownloader.NetworkPerformer", "%s: download complete, flush and send complete status", xVar.f());
                                                } catch (SocketTimeoutException e49) {
                                                    filterInputStream2 = bufferedInputStream;
                                                    socketTimeoutException2 = e49;
                                                } catch (UnknownHostException e56) {
                                                    filterInputStream2 = bufferedInputStream;
                                                    unknownHostException2 = e56;
                                                } catch (IOException e57) {
                                                    filterInputStream2 = bufferedInputStream;
                                                    outputStream = outputStreamE;
                                                    i18 = responseCode;
                                                    iOException = e57;
                                                    i16 = -1;
                                                    cls5 = r26;
                                                } catch (InterruptedException e58) {
                                                    filterInputStream2 = bufferedInputStream;
                                                    interruptedException2 = e58;
                                                } catch (SocketException e59) {
                                                    filterInputStream2 = bufferedInputStream;
                                                    socketException = e59;
                                                } catch (SSLHandshakeException e66) {
                                                    filterInputStream2 = bufferedInputStream;
                                                    sSLHandshakeException = e66;
                                                } catch (Throwable th9) {
                                                    filterInputStream2 = bufferedInputStream;
                                                    outputStream = outputStreamE;
                                                    th6 = th9;
                                                    cls4 = r26;
                                                }
                                                try {
                                                    if (xVar.d()) {
                                                        filterInputStream2 = bufferedInputStream;
                                                        outputStream = outputStreamE;
                                                        i18 = responseCode;
                                                        vVar = new v(xVar, 2, up4.a.f(xVar.e()), contentType);
                                                    } else {
                                                        filterInputStream2 = bufferedInputStream;
                                                        outputStream = outputStreamE;
                                                        i18 = responseCode;
                                                        vVar = new v(xVar, 2, contentLength, contentType);
                                                    }
                                                    up4.a.h(filterInputStream2);
                                                    up4.a.h(outputStream);
                                                    r26 = (qw.o) ((rw.s) bv4.n0.c(r26));
                                                    r26.aa(i16, 0);
                                                    return vVar;
                                                } catch (SocketException e67) {
                                                    e = e67;
                                                    socketException = e;
                                                    m2.d("MicroMsg.ResDownloader.NetworkPerformer", xVar.f() + ": " + socketException.getMessage());
                                                    throw socketException;
                                                } catch (SocketTimeoutException e68) {
                                                    e = e68;
                                                    socketTimeoutException2 = e;
                                                    throw socketTimeoutException2;
                                                } catch (UnknownHostException e69) {
                                                    e = e69;
                                                    unknownHostException2 = e;
                                                    throw unknownHostException2;
                                                } catch (IOException e76) {
                                                    e = e76;
                                                    iOException = e;
                                                    cls5 = r26;
                                                    filterInputStream = filterInputStream2;
                                                    i26 = i18;
                                                    cls3 = cls5;
                                                    up4.a.h(filterInputStream);
                                                    m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: HttpUrlConnection getInputStream failed! %s", xVar.f(), iOException);
                                                    throw new tp4.f(i26, iOException);
                                                } catch (InterruptedException e77) {
                                                    e = e77;
                                                    interruptedException2 = e;
                                                    throw interruptedException2;
                                                } catch (SSLHandshakeException e78) {
                                                    e = e78;
                                                    sSLHandshakeException = e;
                                                    m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: HttpUrlConnection SSLHandshakeException!", xVar.f());
                                                    m2.n("MicroMsg.ResDownloader.NetworkPerformer", sSLHandshakeException, "", new Object[0]);
                                                    throw sSLHandshakeException;
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    th6 = th;
                                                    i26 = i16;
                                                    cls4 = r26;
                                                    filterInputStream = filterInputStream2;
                                                    cls = cls4;
                                                    up4.a.h(filterInputStream);
                                                    up4.a.h(outputStream);
                                                    ((qw.o) ((rw.s) bv4.n0.c(cls))).aa(i26, 0);
                                                    throw th6;
                                                }
                                            } catch (InterruptedException e79) {
                                                interruptedException = e79;
                                                throw interruptedException;
                                            } catch (SocketException e86) {
                                                socketException = e86;
                                                m2.d("MicroMsg.ResDownloader.NetworkPerformer", xVar.f() + ": " + socketException.getMessage());
                                                throw socketException;
                                            } catch (SocketTimeoutException e87) {
                                                socketTimeoutException = e87;
                                                throw socketTimeoutException;
                                            } catch (UnknownHostException e88) {
                                                unknownHostException = e88;
                                                throw unknownHostException;
                                            } catch (SSLHandshakeException e89) {
                                                sSLHandshakeException = e89;
                                                m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: HttpUrlConnection SSLHandshakeException!", xVar.f());
                                                m2.n("MicroMsg.ResDownloader.NetworkPerformer", sSLHandshakeException, "", new Object[0]);
                                                throw sSLHandshakeException;
                                            } catch (IOException e96) {
                                                i17 = responseCode;
                                                iOException = e96;
                                                i16 = -1;
                                                filterInputStream = bufferedInputStream;
                                                i26 = i17;
                                                outputStream = null;
                                                cls3 = r26;
                                                up4.a.h(filterInputStream);
                                                m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: HttpUrlConnection getInputStream failed! %s", xVar.f(), iOException);
                                                throw new tp4.f(i26, iOException);
                                            } catch (Throwable th11) {
                                                th6 = th11;
                                                filterInputStream = bufferedInputStream;
                                                outputStream = null;
                                                cls = r26;
                                                up4.a.h(filterInputStream);
                                                up4.a.h(outputStream);
                                                ((qw.o) ((rw.s) bv4.n0.c(cls))).aa(i26, 0);
                                                throw th6;
                                            }
                                        } catch (InterruptedException e97) {
                                            interruptedException = e97;
                                        } catch (SocketException e98) {
                                            socketException = e98;
                                        } catch (SocketTimeoutException e99) {
                                            socketTimeoutException = e99;
                                        } catch (UnknownHostException e100) {
                                            unknownHostException = e100;
                                        } catch (SSLHandshakeException e101) {
                                            sSLHandshakeException = e101;
                                        } catch (Throwable th12) {
                                            th6 = th12;
                                            filterInputStream = bufferedInputStream;
                                        }
                                    } catch (IOException e102) {
                                        i17 = responseCode;
                                        iOException = e102;
                                        filterInputStream = bufferedInputStream;
                                        i16 = -1;
                                    }
                                } catch (IOException e103) {
                                    iOException = e103;
                                    i16 = -1;
                                    filterInputStream = null;
                                }
                            } catch (IOException e104) {
                                e = e104;
                                iOException = e;
                                i16 = -1;
                                i26 = responseCode;
                                filterInputStream = null;
                                outputStream = null;
                                cls3 = r26;
                                up4.a.h(filterInputStream);
                                m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: HttpUrlConnection getInputStream failed! %s", xVar.f(), iOException);
                                throw new tp4.f(i26, iOException);
                            }
                        }
                    } catch (IOException e105) {
                        e = e105;
                    }
                } catch (InterruptedException e106) {
                    interruptedException = e106;
                } catch (SocketException e107) {
                    socketException = e107;
                } catch (SocketTimeoutException e108) {
                    socketTimeoutException = e108;
                } catch (UnknownHostException e109) {
                    unknownHostException = e109;
                } catch (SSLHandshakeException e110) {
                    sSLHandshakeException = e110;
                } catch (Throwable th13) {
                    th6 = th13;
                    filterInputStream = null;
                }
            } catch (IOException e111) {
                iOException = e111;
                i16 = -1;
            }
            try {
                up4.a.h(filterInputStream);
                m2.e("MicroMsg.ResDownloader.NetworkPerformer", "%s: HttpUrlConnection getInputStream failed! %s", xVar.f(), iOException);
                throw new tp4.f(i26, iOException);
            } catch (Throwable th14) {
                th6 = th14;
                cls2 = cls3;
                i26 = i16;
                cls = cls2;
                up4.a.h(filterInputStream);
                up4.a.h(outputStream);
                ((qw.o) ((rw.s) bv4.n0.c(cls))).aa(i26, 0);
                throw th6;
            }
        } catch (Throwable th15) {
            th6 = th15;
            cls = r26;
        }
    }
}
