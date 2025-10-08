package g71;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public class b implements g {

    /* renamed from: a, reason: collision with root package name */
    public final AssetManager f236449a;

    /* renamed from: b, reason: collision with root package name */
    public InputStream f236450b;

    /* renamed from: c, reason: collision with root package name */
    public long f236451c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f236452d;

    /* renamed from: e, reason: collision with root package name */
    public long f236453e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f236454f = -1;

    /* renamed from: g, reason: collision with root package name */
    public String f236455g;

    public b(Context context) {
        this.f236449a = context.getAssets();
    }

    @Override // g71.g
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        long j16 = this.f236451c;
        if (j16 == 0) {
            return -1;
        }
        if (j16 != -1) {
            try {
                i17 = (int) Math.min(j16, i17);
            } catch (IOException e16) {
                throw new a(e16);
            }
        }
        int i18 = this.f236450b.read(bArr, i16, i17);
        if (i18 == -1) {
            if (this.f236451c == -1) {
                return -1;
            }
            throw new a(new EOFException());
        }
        long j17 = this.f236451c;
        if (j17 != -1) {
            this.f236451c = j17 - i18;
        }
        return i18;
    }

    @Override // g71.g
    public long available() {
        return this.f236454f;
    }

    @Override // g71.g
    public long b(i iVar) throws IOException {
        AssetManager assetManager = this.f236449a;
        try {
            Uri uri = iVar.f236481a;
            long j16 = iVar.f236483c;
            String path = uri.getPath();
            this.f236455g = path;
            if (path.startsWith("/android_asset/")) {
                this.f236455g = this.f236455g.substring(15);
            } else if (this.f236455g.startsWith("/")) {
                this.f236455g = this.f236455g.substring(1);
            }
            this.f236450b = assetManager.open(this.f236455g, 1);
            this.f236453e = -1L;
            AssetFileDescriptor assetFileDescriptorOpenFd = null;
            try {
                assetFileDescriptorOpenFd = assetManager.openFd(this.f236455g);
                this.f236453e = assetFileDescriptorOpenFd.getLength();
            } catch (IOException unused) {
                if (assetFileDescriptorOpenFd != null) {
                }
            } catch (Throwable th6) {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th6;
            }
            try {
                assetFileDescriptorOpenFd.close();
            } catch (IOException unused3) {
            }
            if (this.f236453e == -1) {
                this.f236453e = -1L;
            }
            this.f236454f = this.f236453e - j16;
            if (this.f236450b.skip(j16) < j16) {
                throw new EOFException();
            }
            long j17 = iVar.f236484d;
            if (j17 != -1) {
                this.f236451c = j17;
            } else {
                long jAvailable = this.f236450b.available();
                this.f236451c = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f236451c = -1L;
                }
            }
            this.f236452d = true;
            return this.f236451c;
        } catch (IOException e16) {
            throw new a(e16);
        }
    }

    @Override // g71.g
    public h71.b c() {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(this.f236455g);
        String mimeTypeFromExtension = fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl) : null;
        return TextUtils.isEmpty(mimeTypeFromExtension) ? h71.b.f259554d : h71.b.a(mimeTypeFromExtension);
    }

    @Override // g71.g
    public void close() {
        try {
            try {
                InputStream inputStream = this.f236450b;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e16) {
                throw new a(e16);
            }
        } finally {
            this.f236450b = null;
            if (this.f236452d) {
                this.f236452d = false;
            }
        }
    }

    @Override // g71.g
    public long d() {
        return this.f236453e;
    }
}
