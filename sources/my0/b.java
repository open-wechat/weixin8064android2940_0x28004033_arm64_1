package my0;

import com.tencent.mm.mm7zip.IInStream;
import com.tencent.mm.mm7zip.IOutStream;
import com.tencent.mm.mm7zip.SevenZipException;
import com.tencent.stubs.logger.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public class b implements IInStream, IOutStream {

    /* renamed from: d, reason: collision with root package name */
    public final List f307690d;

    /* renamed from: e, reason: collision with root package name */
    public final int f307691e;

    /* renamed from: f, reason: collision with root package name */
    public final int f307692f;

    /* renamed from: g, reason: collision with root package name */
    public int f307693g;

    /* renamed from: h, reason: collision with root package name */
    public int f307694h;

    /* renamed from: i, reason: collision with root package name */
    public int f307695i;

    /* renamed from: m, reason: collision with root package name */
    public int f307696m;

    /* renamed from: n, reason: collision with root package name */
    public int f307697n;

    /* renamed from: o, reason: collision with root package name */
    public String f307698o;

    /* renamed from: p, reason: collision with root package name */
    public final iy0.h f307699p;

    /* renamed from: q, reason: collision with root package name */
    public final int f307700q;

    /* renamed from: r, reason: collision with root package name */
    public final int f307701r;

    /* renamed from: s, reason: collision with root package name */
    public final HashMap f307702s;

    /* renamed from: t, reason: collision with root package name */
    public final a f307703t;

    public b(String str, int i16, int i17, iy0.h hVar, a aVar, int i18) {
        int i19 = 1024 > i17 ? i17 : 1024;
        ArrayList arrayList = new ArrayList();
        this.f307690d = arrayList;
        this.f307702s = new HashMap();
        this.f307691e = i19;
        if (i17 < 0) {
            throw new IllegalStateException("Maximal size of the byte array stream should be >0");
        }
        if (i19 < 0) {
            throw new IllegalStateException("Initial size of the byte array stream should be >0");
        }
        this.f307692f = i17;
        b();
        b();
        arrayList.add(new byte[0]);
        this.f307695i = 0;
        this.f307693g = 0;
        this.f307694h = 0;
        this.f307696m = i17;
        int i26 = iy0.g.f275072a;
        this.f307700q = i16;
        try {
            this.f307699p = hVar;
        } catch (Exception unused) {
        }
        this.f307703t = aVar;
        this.f307701r = i18;
    }

    public final void a(int i16) {
        int i17 = this.f307695i;
        List list = this.f307690d;
        if (i17 == -1 || (i17 == ((ArrayList) list).size() - 1 && this.f307696m == this.f307694h)) {
            this.f307694h = 0;
            this.f307695i++;
        }
        int i18 = this.f307696m;
        int i19 = this.f307692f;
        if (i18 >= i19) {
            throw new RuntimeException("Maximal size of the byte array stream was reached. (Max size = " + i19 + ")");
        }
        int i26 = ((ArrayList) list).size() + (-1) == -1 ? this.f307691e : this.f307696m << 1;
        if (i26 < 0 || i26 > 10485760) {
            i26 = 10485760;
        }
        int i27 = this.f307696m;
        if (i27 + i26 > i19) {
            i26 = i19 - i27;
        }
        if (i16 == -1 || i26 >= i16) {
            i16 = i26;
        } else if (i27 + i16 >= i19) {
            throw new RuntimeException("Maximal size of the byte array stream was reached. (Max size = " + i19 + ")");
        }
        ((ArrayList) list).add(new byte[i16]);
    }

    public final void b() {
        this.f307690d.clear();
        this.f307693g = 0;
        this.f307694h = 0;
        this.f307695i = -1;
        this.f307696m = 0;
        this.f307697n = -1;
        Log.i("ByteArrayStreamTest", "init , fileName = " + this.f307698o);
    }

    public final void c() {
        int i16 = this.f307697n;
        if (i16 == -1) {
            return;
        }
        if (this.f307693g == i16) {
            this.f307697n = -1;
            return;
        }
        if (i16 > this.f307696m) {
            i(i16, true);
            this.f307697n = -1;
            return;
        }
        int i17 = 0;
        int i18 = 0;
        while (true) {
            List list = this.f307690d;
            if (i17 >= ((ArrayList) list).size()) {
                this.f307695i = ((ArrayList) list).size() - 1;
                int i19 = this.f307696m;
                this.f307694h = i19;
                this.f307693g = i19;
                this.f307697n = -1;
                return;
            }
            int i26 = this.f307696m;
            i18 += i26;
            int i27 = this.f307697n;
            if (i18 > i27) {
                this.f307695i = i17;
                this.f307694h = i26 - (i18 - i27);
                this.f307693g = i27;
                this.f307697n = -1;
                return;
            }
            i17++;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public synchronized void f(byte[] bArr, boolean z16) {
        b();
        int length = bArr.length;
        if (z16) {
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            bArr = bArr2;
        }
        ((ArrayList) this.f307690d).add(bArr);
        this.f307695i = 0;
        this.f307693g = 0;
        this.f307694h = 0;
        this.f307696m = length;
    }

    public final synchronized void i(long j16, boolean z16) {
        if (j16 == 0) {
            synchronized (this) {
                b();
            }
            return;
        }
        if (j16 > this.f307692f) {
            throw new RuntimeException("Maximal size of the byte array stream was reached by setSize(" + j16 + "). Maximal size is " + this.f307692f + " bytes");
        }
        int i16 = this.f307696m;
        if (j16 > i16) {
            if (i16 == 0) {
                int i17 = (int) j16;
                ((ArrayList) this.f307690d).add(new byte[i17]);
                this.f307695i = 0;
                this.f307696m = i17;
            }
            int i18 = this.f307696m;
            int i19 = (int) (j16 - i18);
            if (i18 < i19) {
                this.f307696m = i18 + i18;
                int i26 = i19 - i18;
                a(i26);
                if (z16) {
                    this.f307694h = i26;
                }
            } else if (z16) {
                this.f307694h = (i18 - i18) + i19;
            }
            if (z16) {
                this.f307695i = ((ArrayList) this.f307690d).size() - 1;
                this.f307693g = (int) j16;
            }
            this.f307696m = (int) j16;
        }
        if (j16 < this.f307696m) {
            int i27 = 0;
            for (int i28 = 0; i28 < ((ArrayList) this.f307690d).size(); i28++) {
                i27 += this.f307696m;
                if (i27 >= j16) {
                    for (int size = ((ArrayList) this.f307690d).size() - 1; size > i28; size--) {
                        ((ArrayList) this.f307690d).remove(size);
                    }
                    int i29 = this.f307697n;
                    if (i29 != -1 && i29 > j16) {
                        this.f307697n = (int) j16;
                    } else if (this.f307693g > j16) {
                        int i36 = (int) j16;
                        this.f307693g = i36;
                        this.f307694h = (i36 - i27) + this.f307696m;
                        this.f307695i = i28;
                    }
                    this.f307696m = (int) j16;
                }
            }
        }
    }

    @Override // com.tencent.mm.mm7zip.ISequentialInStream
    public int read(byte[] bArr) {
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (bArr.length >= 0 + length) {
                    if (this.f307697n > this.f307696m) {
                        return 0;
                    }
                    c();
                    int i16 = this.f307693g;
                    int i17 = i16 + length;
                    int i18 = this.f307696m;
                    if (i17 > i18) {
                        length = i18 - i16;
                    }
                    try {
                        this.f307699p.a(this.f307700q + i16, length);
                        if (length > 0) {
                            int i19 = this.f307696m;
                            int i26 = i19 - this.f307694h;
                            if (length <= i26) {
                                i26 = length;
                            }
                            try {
                                iy0.h hVar = this.f307699p;
                                hVar.getClass();
                                hVar.read(bArr, 0, bArr.length);
                            } catch (IOException e16) {
                                Log.e("ByteArrayStreamTestDiff", "IOException\uff0c read1 = " + e16);
                            } catch (Exception e17) {
                                Log.e("ByteArrayStreamTestDiff", "Exception\uff0c read1 = " + e17);
                            }
                            int i27 = this.f307694h + i26;
                            this.f307694h = i27;
                            if (i27 >= i19 && this.f307695i < ((ArrayList) this.f307690d).size() - 1) {
                                this.f307695i++;
                                this.f307694h = 0;
                            }
                        }
                    } catch (Exception e18) {
                        Log.e("ByteArrayStreamTestDiff", "read = " + e18);
                    }
                    this.f307693g += length;
                    if (this.f307702s.get(this.f307698o) != null) {
                        HashMap map = this.f307702s;
                        String str = this.f307698o;
                        map.put(str, Integer.valueOf(((Integer) map.get(str)).intValue() + 1));
                    } else {
                        this.f307702s.put(this.f307698o, 1);
                    }
                    if (length == 0) {
                        f(new byte[0], false);
                        this.f307702s.remove(this.f307698o);
                        a aVar = this.f307703t;
                        if (aVar != null) {
                            ((h) aVar).b(this.f307701r, this.f307698o);
                        }
                    }
                    return length;
                }
            }
            throw new IllegalStateException("Invalid start position (0) and length (" + length + ")");
        }
    }

    @Override // com.tencent.mm.mm7zip.ISeekableStream
    public synchronized long seek(long j16, int i16) {
        int i17;
        try {
            if (i16 != 0) {
                if (i16 == 1) {
                    i17 = this.f307697n;
                    if (i17 == -1) {
                        i17 = this.f307693g;
                    }
                } else {
                    if (i16 != 2) {
                        throw new SevenZipException("Seek: unknown origin: " + i16);
                    }
                    i17 = this.f307696m;
                }
                j16 += i17;
            }
            if (j16 > this.f307692f) {
                throw new RuntimeException("Maximal size of the byte array stream was reached by seek to " + j16 + ", maximal size is " + this.f307692f + " bytes");
            }
            this.f307697n = (int) j16;
        } catch (Throwable th6) {
            throw th6;
        }
        return j16;
    }

    @Override // com.tencent.mm.mm7zip.IOutStream
    public synchronized void setSize(long j16) {
        i(j16, false);
    }

    @Override // com.tencent.mm.mm7zip.ISequentialOutStream
    public int write(byte[] bArr) {
        return bArr.length;
    }
}
