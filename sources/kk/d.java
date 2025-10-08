package kk;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import lk.h;
import lk.i;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    public boolean f290806b;

    /* renamed from: c, reason: collision with root package name */
    public final String f290807c;

    /* renamed from: d, reason: collision with root package name */
    public long f290808d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f290809e;

    /* renamed from: j, reason: collision with root package name */
    public a f290814j;

    /* renamed from: k, reason: collision with root package name */
    public String f290815k;

    /* renamed from: l, reason: collision with root package name */
    public String f290816l;

    /* renamed from: f, reason: collision with root package name */
    public int f290810f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f290811g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f290812h = 0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f290813i = false;

    /* renamed from: m, reason: collision with root package name */
    public int f290817m = 44100;

    /* renamed from: n, reason: collision with root package name */
    public int f290818n = 2;

    /* renamed from: o, reason: collision with root package name */
    public int f290819o = 2;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f290805a = new ArrayList();

    public d(String str) {
        this.f290807c = str;
    }

    public void a() {
        this.f290806b = true;
        this.f290811g = k();
        Object[] objArr = {this.f290807c};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.PcmBufferProvider", "src:%s is complete cache", objArr);
    }

    public void b() {
        a aVar = this.f290814j;
        if (aVar != null) {
            aVar.a();
            a aVar2 = this.f290814j;
            aVar2.getClass();
            int i16 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioPcmCacheFile", "deleteFile", null);
            StringBuilder sb6 = new StringBuilder("deleteFile, fileName:");
            String str = aVar2.f290800b;
            sb6.append(str);
            m2.j("MicroMsg.Mix.AudioPcmCacheFile", sb6.toString(), null);
            r6 r6Var = new r6(z7.a(str));
            if (r6Var.m()) {
                m2.j("MicroMsg.Mix.AudioPcmCacheFile", "delete the piece File", null);
                r6Var.l();
            } else {
                m2.e("MicroMsg.Mix.AudioPcmCacheFile", "file not exist, delete piece File fail", null);
            }
            this.f290814j = null;
        }
    }

    public long c() {
        long j16 = this.f290812h;
        if (j16 > 0) {
            return j16;
        }
        long jK = k() * 3536;
        this.f290812h = jK;
        return jK;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kk.d.d():void");
    }

    public e e(int i16) {
        boolean z16 = this.f290813i;
        if (z16 && this.f290814j != null) {
            return f(i16);
        }
        if (z16 && this.f290814j == null) {
            synchronized (this) {
                d();
            }
            return f(i16);
        }
        ArrayList arrayList = this.f290805a;
        if (arrayList == null || arrayList.size() == 0 || i16 >= this.f290805a.size()) {
            return null;
        }
        return (e) this.f290805a.get(i16);
    }

    public e f(int i16) {
        a aVar;
        int i17;
        e eVarB;
        int i18;
        if (i16 >= this.f290811g || (aVar = this.f290814j) == null || (i17 = i16 * 3536) > aVar.b() || (eVarB = h.a().b()) == null) {
            return null;
        }
        byte[] bArr = eVarB.f290825f;
        int i19 = 0;
        if (bArr == null) {
            eVarB.f290825f = new byte[3536];
        } else {
            Arrays.fill(bArr, 0, bArr.length, (byte) 0);
        }
        System.nanoTime();
        byte[] bArr2 = eVarB.f290825f;
        long j16 = i17;
        int length = bArr2.length;
        a aVar2 = this.f290814j;
        if (aVar2 != null) {
            synchronized (aVar2) {
                if (length == 0) {
                    int i26 = uk.b.f373543a;
                    m2.e("MicroMsg.Mix.AudioPcmCacheFile", "read error, length == 0", null);
                } else {
                    RandomAccessFile randomAccessFile = aVar2.f290799a;
                    if (randomAccessFile == null) {
                        int i27 = uk.b.f373543a;
                        m2.e("MicroMsg.Mix.AudioPcmCacheFile", "read error, randomAccessFile is null", null);
                    } else {
                        try {
                            randomAccessFile.seek(j16);
                            i18 = aVar2.f290799a.read(bArr2, 0, length);
                        } catch (IOException unused) {
                            String str = String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(length), Long.valueOf(j16), Integer.valueOf(aVar2.b()), Integer.valueOf(bArr2.length));
                            int i28 = uk.b.f373543a;
                            m2.e("MicroMsg.Mix.AudioPcmCacheFile", str, null);
                        }
                    }
                }
                i18 = -1;
            }
            i19 = i18;
        }
        if (i19 <= 0) {
            h.a().c(eVarB);
            return null;
        }
        eVarB.f290820a = this.f290816l;
        eVarB.f290821b = this.f290817m;
        eVarB.f290822c = this.f290818n;
        eVarB.f290823d = this.f290819o;
        eVarB.f290824e = i16 * 20;
        return eVarB;
    }

    public synchronized void g() {
        int size = this.f290805a.size();
        for (int i16 = size - 1; i16 >= 0; i16--) {
            e eVar = (e) this.f290805a.remove(i16);
            if (eVar != null) {
                i iVarA = i.a();
                iVarA.getClass();
                if (eVar.f290825f != null) {
                    eVar.a();
                    synchronized (iVarA.f298522b) {
                        iVarA.f298521a.add(0, eVar);
                    }
                }
            }
        }
        i(size);
    }

    public synchronized void h() {
        int size = this.f290805a.size();
        for (int i16 = size - 1; i16 >= 0; i16--) {
            e eVar = (e) this.f290805a.remove(i16);
            if (eVar != null) {
                eVar.f290820a = null;
                eVar.f290825f = null;
            }
        }
        i(size);
    }

    public final void i(int i16) {
        Object[] objArr = {this.f290807c, Integer.valueOf(i16), Boolean.valueOf(this.f290806b), Long.valueOf(this.f290808d), Boolean.valueOf(this.f290809e), Long.valueOf(this.f290812h)};
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.PcmBufferProvider", "resetProvider src:%s, size:%d, complete:%b, duration:%d, supportMixPlay:%b, bufferSize:%d", objArr);
        this.f290805a.clear();
        this.f290806b = false;
        this.f290808d = 0L;
        this.f290809e = false;
        this.f290810f = 0;
        this.f290812h = 0L;
        this.f290813i = false;
        b();
    }

    public synchronized boolean j(String str) {
        if (this.f290813i) {
            Object[] objArr = {this.f290807c};
            int i16 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.PcmBufferProvider", "cache to file has finish, file:%s", objArr);
            return true;
        }
        this.f290815k = str;
        int size = this.f290805a.size();
        if (size > 0) {
            d();
        }
        if (this.f290814j == null) {
            int i17 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.PcmBufferProvider", "cacheFile is null", null);
            this.f290813i = false;
            return false;
        }
        for (int i18 = 0; i18 < size; i18++) {
            e eVar = (e) this.f290805a.get(i18);
            if (i18 == 0) {
                this.f290816l = eVar.f290820a;
                this.f290817m = eVar.f290821b;
                this.f290819o = eVar.f290823d;
                this.f290818n = eVar.f290822c;
            }
            if (eVar != null) {
                byte[] bArr = eVar.f290825f;
                if (!l(bArr, i18 * 3536, bArr.length)) {
                    b();
                    int i19 = uk.b.f373543a;
                    m2.e("MicroMsg.Mix.PcmBufferProvider", "setCacheToFile fail", null);
                    this.f290813i = false;
                    return false;
                }
            }
        }
        this.f290813i = true;
        for (int i26 = size - 1; i26 >= 0; i26--) {
            e eVar2 = (e) this.f290805a.remove(i26);
            if (eVar2 != null) {
                i iVarA = i.a();
                iVarA.getClass();
                if (eVar2.f290825f != null) {
                    eVar2.a();
                    synchronized (iVarA.f298522b) {
                        iVarA.f298521a.add(0, eVar2);
                    }
                }
            }
        }
        Object[] objArr2 = {this.f290807c};
        int i27 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.PcmBufferProvider", "setCacheToFile finish, src:%s", objArr2);
        return true;
    }

    public int k() {
        int i16 = this.f290811g;
        return (i16 <= 0 || !this.f290806b) ? this.f290805a.size() : i16;
    }

    public boolean l(byte[] bArr, long j16, int i16) {
        a aVar = this.f290814j;
        boolean z16 = false;
        if (aVar == null) {
            return false;
        }
        synchronized (aVar) {
            if (i16 == 0) {
                int i17 = uk.b.f373543a;
                m2.e("MicroMsg.Mix.AudioPcmCacheFile", "write error, length == 0", null);
            } else {
                RandomAccessFile randomAccessFile = aVar.f290799a;
                if (randomAccessFile == null) {
                    int i18 = uk.b.f373543a;
                    m2.e("MicroMsg.Mix.AudioPcmCacheFile", "write error, randomAccessFile is null", null);
                } else {
                    try {
                        randomAccessFile.seek(j16);
                        aVar.f290799a.write(bArr, 0, i16);
                        z16 = true;
                    } catch (IOException unused) {
                        String str = String.format("Error writing %d bytes to from buffer with size %d", Integer.valueOf(i16), Integer.valueOf(bArr.length));
                        int i19 = uk.b.f373543a;
                        m2.e("MicroMsg.Mix.AudioPcmCacheFile", str, null);
                    }
                }
            }
        }
        return z16;
    }

    public void m(e eVar) {
        this.f290810f = this.f290810f + 1;
        eVar.f290824e = r0 * 20;
        ArrayList arrayList = this.f290805a;
        if (arrayList != null) {
            arrayList.add(eVar);
        }
    }
}
