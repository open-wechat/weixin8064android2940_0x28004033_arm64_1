package g71;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;

/* loaded from: classes8.dex */
public class c0 implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f236456a;

    /* renamed from: b, reason: collision with root package name */
    public Uri f236457b;

    /* renamed from: c, reason: collision with root package name */
    public AssetFileDescriptor f236458c;

    /* renamed from: d, reason: collision with root package name */
    public InputStream f236459d;

    /* renamed from: e, reason: collision with root package name */
    public long f236460e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f236461f;

    /* renamed from: g, reason: collision with root package name */
    public String f236462g = null;

    /* renamed from: h, reason: collision with root package name */
    public long f236463h = -1;

    /* renamed from: i, reason: collision with root package name */
    public long f236464i = -1;

    public c0(Context context) {
        this.f236456a = context.getResources();
    }

    @Override // g71.g
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        long j16 = this.f236460e;
        if (j16 == 0) {
            return -1;
        }
        if (j16 != -1) {
            try {
                i17 = (int) Math.min(j16, i17);
            } catch (IOException e16) {
                throw new b0(e16);
            }
        }
        int i18 = this.f236459d.read(bArr, i16, i17);
        if (i18 == -1) {
            if (this.f236460e == -1) {
                return -1;
            }
            throw new b0(new EOFException());
        }
        long j17 = this.f236460e;
        if (j17 != -1) {
            this.f236460e = j17 - i18;
        }
        return i18;
    }

    @Override // g71.g
    public long available() {
        return this.f236464i;
    }

    @Override // g71.g
    public long b(i iVar) throws Resources.NotFoundException, NumberFormatException, IOException {
        try {
            Uri uri = iVar.f236481a;
            long j16 = iVar.f236483c;
            this.f236457b = uri;
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new b0("URI must use scheme android.resource");
            }
            try {
                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f236456a.openRawResourceFd(Integer.parseInt(this.f236457b.getLastPathSegment()));
                this.f236458c = assetFileDescriptorOpenRawResourceFd;
                long length = assetFileDescriptorOpenRawResourceFd.getLength();
                this.f236463h = length;
                this.f236464i = length - j16;
                FileInputStream fileInputStream = new FileInputStream(this.f236458c.getFileDescriptor());
                this.f236459d = fileInputStream;
                if (fileInputStream.markSupported()) {
                    this.f236462g = URLConnection.guessContentTypeFromStream(this.f236459d);
                }
                this.f236459d.skip(this.f236458c.getStartOffset());
                if (this.f236459d.skip(j16) < j16) {
                    throw new EOFException();
                }
                long j17 = iVar.f236484d;
                long j18 = -1;
                if (j17 != -1) {
                    this.f236460e = j17;
                } else {
                    long length2 = this.f236458c.getLength();
                    if (length2 != -1) {
                        j18 = length2 - j16;
                    }
                    this.f236460e = j18;
                }
                this.f236461f = true;
                return this.f236460e;
            } catch (NumberFormatException unused) {
                throw new b0("Resource identifier must be an integer.");
            }
        } catch (IOException e16) {
            throw new b0(e16);
        }
    }

    @Override // g71.g
    public h71.b c() {
        return TextUtils.isEmpty(this.f236462g) ? h71.b.f259554d : h71.b.a(this.f236462g);
    }

    @Override // g71.g
    public void close() {
        this.f236457b = null;
        try {
            try {
                InputStream inputStream = this.f236459d;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f236459d = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f236458c;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e16) {
                        throw new b0(e16);
                    }
                } finally {
                    this.f236458c = null;
                    if (this.f236461f) {
                        this.f236461f = false;
                    }
                }
            } catch (Throwable th6) {
                this.f236459d = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.f236458c;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.f236458c = null;
                        if (this.f236461f) {
                            this.f236461f = false;
                        }
                        throw th6;
                    } catch (IOException e17) {
                        throw new b0(e17);
                    }
                } finally {
                    this.f236458c = null;
                    if (this.f236461f) {
                        this.f236461f = false;
                    }
                }
            }
        } catch (IOException e18) {
            throw new b0(e18);
        }
    }

    @Override // g71.g
    public long d() {
        return this.f236463h;
    }
}
