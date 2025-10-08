package h9;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public final class d implements k {

    /* renamed from: a, reason: collision with root package name */
    public final AssetManager f259949a;

    /* renamed from: b, reason: collision with root package name */
    public final m0 f259950b;

    /* renamed from: c, reason: collision with root package name */
    public Uri f259951c;

    /* renamed from: d, reason: collision with root package name */
    public InputStream f259952d;

    /* renamed from: e, reason: collision with root package name */
    public long f259953e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f259954f;

    public d(Context context, m0 m0Var) {
        this.f259949a = context.getAssets();
        this.f259950b = m0Var;
    }

    @Override // h9.k
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        long j16 = this.f259953e;
        if (j16 == 0) {
            return -1;
        }
        if (j16 != -1) {
            try {
                i17 = (int) Math.min(j16, i17);
            } catch (IOException e16) {
                throw new c(e16);
            }
        }
        int i18 = this.f259952d.read(bArr, i16, i17);
        if (i18 == -1) {
            if (this.f259953e == -1) {
                return -1;
            }
            throw new c(new EOFException());
        }
        long j17 = this.f259953e;
        if (j17 != -1) {
            this.f259953e = j17 - i18;
        }
        m0 m0Var = this.f259950b;
        if (m0Var != null) {
            m0Var.a(this, i18);
        }
        return i18;
    }

    @Override // h9.k
    public long b(n nVar) throws IOException {
        try {
            Uri uri = nVar.f259990a;
            long j16 = nVar.f259993d;
            this.f259951c = uri;
            String path = uri.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            InputStream inputStreamOpen = this.f259949a.open(path, 1);
            this.f259952d = inputStreamOpen;
            if (inputStreamOpen.skip(j16) < j16) {
                throw new EOFException();
            }
            long j17 = nVar.f259994e;
            if (j17 != -1) {
                this.f259953e = j17;
            } else {
                long jAvailable = this.f259952d.available();
                this.f259953e = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f259953e = -1L;
                }
            }
            this.f259954f = true;
            m0 m0Var = this.f259950b;
            if (m0Var != null) {
                m0Var.d(this, nVar);
            }
            return this.f259953e;
        } catch (IOException e16) {
            throw new c(e16);
        }
    }

    @Override // h9.k
    public void close() {
        m0 m0Var = this.f259950b;
        this.f259951c = null;
        try {
            try {
                InputStream inputStream = this.f259952d;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e16) {
                throw new c(e16);
            }
        } finally {
            this.f259952d = null;
            if (this.f259954f) {
                this.f259954f = false;
                if (m0Var != null) {
                    m0Var.b(this);
                }
            }
        }
    }

    @Override // h9.k
    public Uri getUri() {
        return this.f259951c;
    }
}
