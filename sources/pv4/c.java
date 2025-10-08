package pv4;

import android.content.Context;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.PowerManager;
import android.os.WorkSource;
import com.tencent.rtmp.TXLiveConstants;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.HashMap;
import u3.j;

/* loaded from: classes9.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public Context f331148a;

    /* renamed from: b, reason: collision with root package name */
    public final a f331149b;

    public c(a aVar) {
        this.f331149b = aVar;
    }

    public final void a(d dVar) throws Throwable {
        HttpURLConnection httpURLConnection;
        String scheme = dVar.f331151e.getScheme();
        if (scheme == null || !(scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https"))) {
            throw new qv4.a(1105, "Can only download HTTP/HTTPS, uri = " + dVar.f331151e);
        }
        try {
            HttpURLConnection httpURLConnection2 = null;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(dVar.f331151e.toString()).openConnection();
                    try {
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setInstanceFollowRedirects(false);
                        httpURLConnection.setConnectTimeout(((qv4.c) dVar.h()).f340533a);
                        httpURLConnection.setReadTimeout(((qv4.c) dVar.h()).f340533a);
                        HashMap map = dVar.f331158o;
                        if (map != null) {
                            for (String str : map.keySet()) {
                                httpURLConnection.addRequestProperty(str, (String) map.get(str));
                            }
                        }
                        if (dVar.f331152f.exists()) {
                            dVar.f331156m = 0L;
                            File file = dVar.f331152f;
                            if (file != null) {
                                file.delete();
                            }
                        }
                        dVar.f331150d = TXLiveConstants.PLAY_EVT_CHANGE_ROTATION;
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode == 200 || responseCode == 206) {
                            if (!c(dVar, httpURLConnection)) {
                                throw new qv4.a(1104, "Transfer-Encoding not found as well as can't know size of download, giving up");
                            }
                            e(dVar, httpURLConnection);
                        } else {
                            if (responseCode != 307) {
                                if (responseCode == 404 || responseCode == 416 || responseCode == 500 || responseCode == 503) {
                                    throw new qv4.a(responseCode, httpURLConnection.getResponseMessage());
                                }
                                switch (responseCode) {
                                    case 301:
                                    case 302:
                                    case 303:
                                        break;
                                    default:
                                        throw new qv4.a(1101, "Unhandled HTTP response:" + responseCode + " message:" + httpURLConnection.getResponseMessage());
                                }
                            }
                            if (dVar.f331155i >= 5) {
                                throw new qv4.a(1103, "too many redirects, redirect count = " + dVar.f331155i);
                            }
                            dVar.f331151e = Uri.parse(httpURLConnection.getHeaderField("Location"));
                            dVar.f331155i++;
                            dVar.f331150d = 2030;
                        }
                        httpURLConnection.disconnect();
                    } catch (SocketTimeoutException unused) {
                        httpURLConnection2 = httpURLConnection;
                        qv4.c cVar = (qv4.c) dVar.h();
                        int i16 = cVar.f340534b + 1;
                        cVar.f340534b = i16;
                        float f16 = cVar.f340533a;
                        cVar.f340533a = (int) (f16 + (1.0f * f16));
                        if (!(i16 < 3)) {
                            throw new qv4.a(1106, "Connection time out after maximum retires attempted");
                        }
                        dVar.f331150d = 2030;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (IOException unused2) {
                        throw new qv4.a(1102, "Trouble with low-level socket errors");
                    } catch (Throwable th6) {
                        th = th6;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (SocketTimeoutException unused3) {
                } catch (IOException unused4) {
                }
            } catch (Throwable th7) {
                th = th7;
                httpURLConnection = null;
            }
        } catch (MalformedURLException unused5) {
            throw new qv4.a(1105, "URI is malformed.");
        }
    }

    public void b(d dVar) {
        Context context = this.f331148a;
        b bVar = new b();
        if (context != null && j.a(context, "android.permission.WAKE_LOCK") == 0) {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "downloader");
            bVar.f331146a = wakeLockNewWakeLock;
            if (!wakeLockNewWakeLock.isHeld()) {
                bVar.f331146a.setWorkSource(new WorkSource());
                PowerManager.WakeLock wakeLock = bVar.f331146a;
                ie0.a.c(wakeLock, "com/tencent/mm/toolkit/downloader/DownloadPerformerImpl$Locker", "lock", "(Landroid/content/Context;)Lcom/tencent/mm/toolkit/downloader/DownloadPerformerImpl$Locker;", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                wakeLock.acquire();
                ie0.a.f(wakeLock, "com/tencent/mm/toolkit/downloader/DownloadPerformerImpl$Locker", "lock", "(Landroid/content/Context;)Lcom/tencent/mm/toolkit/downloader/DownloadPerformerImpl$Locker;", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            }
            WifiManager.WifiLock wifiLockCreateWifiLock = ((WifiManager) context.getSystemService("wifi")).createWifiLock("WIFI LOCK : downloader");
            bVar.f331147b = wifiLockCreateWifiLock;
            if (!wifiLockCreateWifiLock.isHeld()) {
                bVar.f331147b.acquire();
            }
        }
        do {
            try {
                try {
                    dVar.f331150d = TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC;
                    a(dVar);
                } catch (qv4.a e16) {
                    int i16 = e16.f340532d;
                    String localizedMessage = e16.getLocalizedMessage();
                    dVar.f331150d = 2040;
                    File file = dVar.f331153g;
                    if (file != null) {
                        file.delete();
                    }
                    File file2 = dVar.f331152f;
                    if (file2 != null) {
                        file2.delete();
                    }
                    this.f331149b.b(dVar, i16, localizedMessage);
                }
            } catch (Throwable th6) {
                bVar.a();
                throw th6;
            }
        } while (dVar.f331150d == 2060);
        bVar.a();
    }

    public final boolean c(d dVar, HttpURLConnection httpURLConnection) throws NumberFormatException {
        long j16;
        if (dVar.f331157n != -1) {
            return true;
        }
        String headerField = httpURLConnection.getHeaderField("Transfer-Encoding");
        if (headerField != null && headerField.equalsIgnoreCase("chunked")) {
            return true;
        }
        try {
            j16 = Long.parseLong(httpURLConnection.getHeaderField("Content-Length"));
            try {
                dVar.f331157n = dVar.f331156m + j16;
            } catch (NumberFormatException unused) {
            }
        } catch (NumberFormatException unused2) {
            j16 = -1;
        }
        return j16 != -1;
    }

    public final void d(d dVar, InputStream inputStream, OutputStream outputStream, FileDescriptor fileDescriptor) throws Throwable {
        int i16;
        dVar.f331150d = TXLiveConstants.PLAY_EVT_GET_MESSAGE;
        byte[] bArr = new byte[4096];
        long j16 = dVar.f331157n;
        long j17 = 0;
        while (!dVar.f331154h) {
            try {
                i16 = inputStream.read(bArr);
            } catch (IOException e16) {
                i16 = "unexpected end of stream".equals(e16.getMessage()) ? -1 : Integer.MIN_VALUE;
            }
            long j18 = dVar.f331156m;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j19 = jCurrentTimeMillis - j17;
            a aVar = this.f331149b;
            if (j19 > 1000) {
                if (j16 != -1 && j16 > 0) {
                    long j26 = (100 * j18) / j16;
                    aVar.getClass();
                }
                j17 = jCurrentTimeMillis;
            }
            if (i16 == -1) {
                dVar.f331150d = 2020;
                try {
                    if (!dVar.f331152f.renameTo(dVar.f331153g)) {
                        throw new qv4.a(1001, "Cannot rename intermediate file to dest file!");
                    }
                    dVar.i();
                    aVar.a(dVar);
                    return;
                } catch (qv4.a e17) {
                    throw new qv4.a(e17.f340532d, e17.getLocalizedMessage());
                }
            }
            if (i16 == Integer.MIN_VALUE) {
                throw new qv4.a(1102, "Failed reading http response");
            }
            boolean z16 = false;
            if (fileDescriptor.valid()) {
                try {
                    outputStream.write(bArr, 0, i16);
                    outputStream.flush();
                    fileDescriptor.sync();
                    z16 = true;
                } catch (IOException unused) {
                }
            }
            if (!z16) {
                throw new qv4.a(1001, "Failed writing file");
            }
            dVar.f331156m = j18 + i16;
        }
        throw new qv4.a(1201, "Download cancelled");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void e(d dVar, HttpURLConnection httpURLConnection) throws Throwable {
        boolean zCreateNewFile;
        ?? fileOutputStream;
        File file = new File(dVar.f331152f.getPath());
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            zCreateNewFile = file.createNewFile();
        } catch (IOException unused) {
            zCreateNewFile = false;
        }
        if (!zCreateNewFile) {
            throw new qv4.a(1001, "Error in creating prepare file");
        }
        OutputStream bufferedOutputStream = null;
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                fileOutputStream = new FileOutputStream(file, true);
                try {
                    FileDescriptor fd6 = fileOutputStream.getFD();
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    d(dVar, inputStream, bufferedOutputStream, fd6);
                    f.a(inputStream);
                    f.a(bufferedOutputStream);
                } catch (IOException unused2) {
                    bufferedOutputStream = inputStream;
                    fileOutputStream = fileOutputStream;
                    try {
                        if (bufferedOutputStream != null) {
                            throw new qv4.a(1001, "Error in writing download contents to the destination file");
                        }
                        throw new qv4.a(1102, "Error in creating input stream");
                    } catch (Throwable th6) {
                        th = th6;
                        f.a(bufferedOutputStream);
                        f.a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    bufferedOutputStream = inputStream;
                    f.a(bufferedOutputStream);
                    f.a(fileOutputStream);
                    throw th;
                }
            } catch (IOException unused3) {
                fileOutputStream = bufferedOutputStream;
            } catch (Throwable th8) {
                th = th8;
                fileOutputStream = bufferedOutputStream;
            }
        } catch (IOException unused4) {
            fileOutputStream = 0;
        } catch (Throwable th9) {
            th = th9;
            fileOutputStream = 0;
        }
    }
}
