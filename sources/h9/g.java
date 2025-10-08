package h9;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public final class g implements k {

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f259964a;

    /* renamed from: b, reason: collision with root package name */
    public final m0 f259965b;

    /* renamed from: c, reason: collision with root package name */
    public Uri f259966c;

    /* renamed from: d, reason: collision with root package name */
    public AssetFileDescriptor f259967d;

    /* renamed from: e, reason: collision with root package name */
    public InputStream f259968e;

    /* renamed from: f, reason: collision with root package name */
    public long f259969f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f259970g;

    public g(Context context, m0 m0Var) {
        this.f259964a = context.getContentResolver();
        this.f259965b = m0Var;
    }

    @Override // h9.k
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        long j16 = this.f259969f;
        if (j16 == 0) {
            return -1;
        }
        if (j16 != -1) {
            try {
                i17 = (int) Math.min(j16, i17);
            } catch (IOException e16) {
                throw new f(e16);
            }
        }
        int i18 = this.f259968e.read(bArr, i16, i17);
        if (i18 == -1) {
            if (this.f259969f == -1) {
                return -1;
            }
            throw new f(new EOFException());
        }
        long j17 = this.f259969f;
        if (j17 != -1) {
            this.f259969f = j17 - i18;
        }
        m0 m0Var = this.f259965b;
        if (m0Var != null) {
            m0Var.a(this, i18);
        }
        return i18;
    }

    @Override // h9.k
    public long b(n nVar) throws f, EOFException, FileNotFoundException {
        try {
            Uri uri = nVar.f259990a;
            long j16 = nVar.f259993d;
            this.f259966c = uri;
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f259964a.openAssetFileDescriptor(uri, "r");
            this.f259967d = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new FileNotFoundException("Could not open file descriptor for: " + this.f259966c);
            }
            this.f259968e = new FileInputStream(this.f259967d.getFileDescriptor());
            long startOffset = this.f259967d.getStartOffset();
            long jSkip = this.f259968e.skip(startOffset + j16) - startOffset;
            if (jSkip != j16) {
                throw new EOFException();
            }
            long j17 = nVar.f259994e;
            if (j17 != -1) {
                this.f259969f = j17;
            } else {
                long length = this.f259967d.getLength();
                if (length == -1) {
                    long jAvailable = this.f259968e.available();
                    this.f259969f = jAvailable;
                    if (jAvailable == 0) {
                        this.f259969f = -1L;
                    }
                } else {
                    this.f259969f = length - jSkip;
                }
            }
            this.f259970g = true;
            m0 m0Var = this.f259965b;
            if (m0Var != null) {
                m0Var.d(this, nVar);
            }
            return this.f259969f;
        } catch (IOException e16) {
            throw new f(e16);
        }
    }

    @Override // h9.k
    public void close() {
        m0 m0Var = this.f259965b;
        this.f259966c = null;
        try {
            try {
                InputStream inputStream = this.f259968e;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f259968e = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f259967d;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e16) {
                        throw new f(e16);
                    }
                } finally {
                    this.f259967d = null;
                    if (this.f259970g) {
                        this.f259970g = false;
                        if (m0Var != null) {
                            m0Var.b(this);
                        }
                    }
                }
            } catch (IOException e17) {
                throw new f(e17);
            }
        } catch (Throwable th6) {
            this.f259968e = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f259967d;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f259967d = null;
                    if (this.f259970g) {
                        this.f259970g = false;
                        if (m0Var != null) {
                            m0Var.b(this);
                        }
                    }
                    throw th6;
                } catch (IOException e18) {
                    throw new f(e18);
                }
            } finally {
                this.f259967d = null;
                if (this.f259970g) {
                    this.f259970g = false;
                    if (m0Var != null) {
                        m0Var.b(this);
                    }
                }
            }
        }
    }

    @Override // h9.k
    public Uri getUri() {
        return this.f259966c;
    }
}
