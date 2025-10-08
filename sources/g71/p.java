package g71;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes8.dex */
public class p implements g {

    /* renamed from: b, reason: collision with root package name */
    public RandomAccessFile f236530b;

    /* renamed from: c, reason: collision with root package name */
    public String f236531c;

    /* renamed from: d, reason: collision with root package name */
    public long f236532d;

    /* renamed from: f, reason: collision with root package name */
    public boolean f236534f;

    /* renamed from: g, reason: collision with root package name */
    public Uri f236535g;

    /* renamed from: e, reason: collision with root package name */
    public long f236533e = -1;

    /* renamed from: a, reason: collision with root package name */
    public final j0 f236529a = null;

    @Override // g71.g
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        long j16 = this.f236532d;
        if (j16 == 0) {
            return -1;
        }
        try {
            int i18 = this.f236530b.read(bArr, i16, (int) Math.min(j16, i17));
            if (i18 > 0) {
                this.f236532d -= i18;
                j0 j0Var = this.f236529a;
                if (j0Var != null) {
                    ((j) j0Var).a(i18);
                }
            }
            return i18;
        } catch (IOException e16) {
            throw new o(e16);
        }
    }

    @Override // g71.g
    public long available() {
        return this.f236533e;
    }

    @Override // g71.g
    public long b(i iVar) throws IOException {
        try {
            Uri uri = iVar.f236481a;
            long j16 = iVar.f236483c;
            this.f236535g = uri;
            RandomAccessFile randomAccessFile = new RandomAccessFile(iVar.f236481a.getPath(), "r");
            this.f236530b = randomAccessFile;
            randomAccessFile.seek(j16);
            long length = iVar.f236484d;
            if (length == -1) {
                length = this.f236530b.length() - j16;
            }
            this.f236532d = length;
            this.f236533e = this.f236530b.length() - j16;
            if (this.f236532d < 0) {
                throw new EOFException();
            }
            this.f236534f = true;
            j0 j0Var = this.f236529a;
            if (j0Var != null) {
                ((j) j0Var).c();
            }
            return this.f236532d;
        } catch (IOException e16) {
            throw new o(e16);
        }
    }

    @Override // g71.g
    public h71.b c() {
        String type = e71.a.a().f219492a.getContentResolver().getType(this.f236535g);
        return type == null ? h71.b.f259555e : h71.b.a(type);
    }

    @Override // g71.g
    public void close() {
        j0 j0Var = this.f236529a;
        this.f236531c = null;
        RandomAccessFile randomAccessFile = this.f236530b;
        if (randomAccessFile != null) {
            try {
                try {
                    randomAccessFile.close();
                } catch (IOException e16) {
                    throw new o(e16);
                }
            } finally {
                this.f236530b = null;
                if (this.f236534f) {
                    this.f236534f = false;
                    if (j0Var != null) {
                        ((j) j0Var).b();
                    }
                }
            }
        }
    }

    @Override // g71.g
    public long d() {
        try {
            return this.f236530b.length();
        } catch (IOException unused) {
            return 0L;
        }
    }
}
