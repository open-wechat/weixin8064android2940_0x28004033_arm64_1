package xm5;

import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class a extends OutputStream {

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f425439i = new byte[0];

    /* renamed from: d, reason: collision with root package name */
    public final List f425440d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public int f425441e;

    /* renamed from: f, reason: collision with root package name */
    public int f425442f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f425443g;

    /* renamed from: h, reason: collision with root package name */
    public int f425444h;

    public a() {
        synchronized (this) {
            a(1024);
        }
    }

    public final void a(int i16) {
        int i17 = this.f425441e;
        List list = this.f425440d;
        if (i17 < list.size() - 1) {
            this.f425442f += this.f425443g.length;
            int i18 = this.f425441e + 1;
            this.f425441e = i18;
            this.f425443g = (byte[]) list.get(i18);
            return;
        }
        byte[] bArr = this.f425443g;
        if (bArr == null) {
            this.f425442f = 0;
        } else {
            i16 = Math.max(bArr.length << 1, i16 - this.f425442f);
            this.f425442f += this.f425443g.length;
        }
        this.f425441e++;
        byte[] bArr2 = new byte[i16];
        this.f425443g = bArr2;
        list.add(bArr2);
    }

    public synchronized byte[] b() {
        int i16 = this.f425444h;
        if (i16 == 0) {
            return f425439i;
        }
        byte[] bArr = new byte[i16];
        Iterator it = ((ArrayList) this.f425440d).iterator();
        int i17 = 0;
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            int iMin = Math.min(bArr2.length, i16);
            System.arraycopy(bArr2, 0, bArr, i17, iMin);
            i17 += iMin;
            i16 -= iMin;
            if (i16 == 0) {
                break;
            }
        }
        return bArr;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public String toString() {
        return new String(b(), Charset.defaultCharset());
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) {
        int i18;
        if (i16 < 0 || i16 > bArr.length || i17 < 0 || (i18 = i16 + i17) > bArr.length || i18 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i17 == 0) {
            return;
        }
        synchronized (this) {
            int i19 = this.f425444h;
            int i26 = i19 + i17;
            int i27 = i19 - this.f425442f;
            while (i17 > 0) {
                int iMin = Math.min(i17, this.f425443g.length - i27);
                System.arraycopy(bArr, i18 - i17, this.f425443g, i27, iMin);
                i17 -= iMin;
                if (i17 > 0) {
                    a(i26);
                    i27 = 0;
                }
            }
            this.f425444h = i26;
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i16) {
        int i17 = this.f425444h;
        int i18 = i17 - this.f425442f;
        if (i18 == this.f425443g.length) {
            a(i17 + 1);
            i18 = 0;
        }
        this.f425443g[i18] = (byte) i16;
        this.f425444h++;
    }
}
