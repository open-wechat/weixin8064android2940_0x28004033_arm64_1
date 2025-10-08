package pv4;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.liteav.TXLiteAVCode;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class d implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public int f331150d;

    /* renamed from: e, reason: collision with root package name */
    public Uri f331151e;

    /* renamed from: f, reason: collision with root package name */
    public File f331152f;

    /* renamed from: g, reason: collision with root package name */
    public File f331153g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f331154h = false;

    /* renamed from: i, reason: collision with root package name */
    public int f331155i = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f331156m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f331157n = -1;

    /* renamed from: o, reason: collision with root package name */
    public HashMap f331158o;

    /* renamed from: p, reason: collision with root package name */
    public qv4.e f331159p;

    /* renamed from: q, reason: collision with root package name */
    public qv4.d f331160q;

    /* renamed from: r, reason: collision with root package name */
    public qv4.b f331161r;

    public d(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new NullPointerException("uri is invalid!");
        }
        Uri uri = Uri.parse(str);
        this.f331158o = new HashMap();
        this.f331150d = 2000;
        this.f331151e = uri;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        ((d) obj).getClass();
        return 0;
    }

    public qv4.d h() {
        qv4.d dVar = this.f331160q;
        if (dVar != null) {
            return dVar;
        }
        this.f331160q = new qv4.c();
        return h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.BufferedInputStream, java.io.InputStream] */
    public void i() throws Throwable {
        boolean z16;
        ?? bufferedInputStream;
        qv4.e eVar = this.f331159p;
        if (eVar != null) {
            g gVar = (g) eVar;
            gVar.getClass();
            File file = this.f331153g;
            String str = gVar.f331163a;
            if (file == null || !file.exists()) {
                z16 = false;
            } else {
                DigestInputStream digestInputStream = null;
                try {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                        try {
                            digestInputStream = new DigestInputStream(bufferedInputStream, MessageDigest.getInstance("MD5"));
                            while (digestInputStream.read(new byte[4096]) > 0) {
                            }
                            if (e.a(digestInputStream.getMessageDigest().digest()).equalsIgnoreCase(str)) {
                                f.a(digestInputStream);
                                z16 = true;
                            }
                        } catch (IOException | NoSuchAlgorithmException unused) {
                            digestInputStream = bufferedInputStream;
                        } catch (Throwable th6) {
                            th = th6;
                            f.a(bufferedInputStream);
                            throw th;
                        }
                    } catch (IOException | NoSuchAlgorithmException unused2) {
                    }
                    f.a(digestInputStream);
                    z16 = false;
                } catch (Throwable th7) {
                    th = th7;
                    bufferedInputStream = digestInputStream;
                }
            }
            if (!z16) {
                throw new qv4.a(TXLiteAVCode.WARNING_SPEAKER_DEVICE_EMPTY, "File MD5 is invalid.");
            }
        }
    }
}
