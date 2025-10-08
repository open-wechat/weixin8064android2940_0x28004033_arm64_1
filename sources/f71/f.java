package f71;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i1;
import g71.i0;
import g71.p;
import g71.y;
import java.io.IOException;
import java.util.NavigableSet;

/* loaded from: classes8.dex */
public final class f implements g71.g {

    /* renamed from: b */
    public int f226176b;

    /* renamed from: c */
    public long f226177c;

    /* renamed from: d */
    public long f226178d;

    /* renamed from: e */
    public final b f226179e;

    /* renamed from: f */
    public final g71.g f226180f;

    /* renamed from: g */
    public final g71.g f226181g;

    /* renamed from: h */
    public final g71.g f226182h;

    /* renamed from: i */
    public final e f226183i;

    /* renamed from: j */
    public g71.g f226184j;

    /* renamed from: k */
    public Uri f226185k;

    /* renamed from: l */
    public int f226186l;

    /* renamed from: m */
    public String f226187m;

    /* renamed from: n */
    public String f226188n;

    /* renamed from: o */
    public long f226189o;

    /* renamed from: p */
    public long f226190p;

    /* renamed from: q */
    public int f226191q;

    /* renamed from: r */
    public i f226192r;

    /* renamed from: s */
    public boolean f226193s;

    /* renamed from: t */
    public long f226194t;

    /* renamed from: u */
    public boolean f226195u;

    /* renamed from: a */
    public long f226175a = 0;

    /* renamed from: v */
    public String f226196v = "";

    public f(b bVar, g71.g gVar, g71.g gVar2, g71.f fVar, boolean z16, boolean z17, e eVar) {
        this.f226179e = bVar;
        this.f226180f = gVar2;
        this.f226182h = gVar;
        if (fVar != null) {
            this.f226181g = new i0(gVar, fVar);
        } else {
            this.f226181g = null;
        }
        this.f226183i = eVar;
    }

    @Override // g71.g
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        Uri uri;
        try {
            if (!this.f226195u && (this.f226184j instanceof p) && e71.a.a().f219493b) {
                String strF = f();
                StringBuilder sb6 = new StringBuilder("read from cache ");
                p pVar = (p) this.f226184j;
                if (TextUtils.isEmpty(pVar.f236531c) && (uri = pVar.f236535g) != null) {
                    pVar.f236531c = uri.toString();
                }
                sb6.append(pVar.f236531c);
                sb6.append(", fileSize=");
                sb6.append(this.f226184j.available());
                j71.g.p(4, strF, sb6.toString(), null);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iA = this.f226184j.a(bArr, i16, i17);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            boolean z16 = this.f226195u;
            g71.g gVar = this.f226180f;
            if (!z16) {
                if (this.f226184j != gVar && e71.a.a().f219505n != null && this.f226191q == 90 && URLUtil.isNetworkUrl(this.f226185k.toString()) && this.f226183i != null) {
                    String str = this.f226187m;
                    long j16 = this.f226175a;
                    j71.g.p(3, "DataSourceBuilder", String.format("onHttpUpstreamServerCost, videoUuid:%s, httpDnsCost:%s, httpConnectCost:%s, httpFirstRecvCost:%s", str, Long.valueOf(j16), Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis2)), null);
                    if (e71.a.a().f219505n != null) {
                        e71.a.a().f219505n.getClass();
                    }
                }
                this.f226195u = true;
            }
            if (iA >= 0) {
                if (this.f226184j == gVar) {
                    this.f226194t += iA;
                } else {
                    this.f226176b += iA;
                    this.f226177c += jCurrentTimeMillis2;
                }
                long j17 = iA;
                this.f226189o += j17;
                long j18 = this.f226190p;
                if (j18 != -1) {
                    this.f226190p = j18 - j17;
                }
            } else {
                i();
                e();
                if (this.f226190p > 0) {
                    j();
                    return a(bArr, i16, i17);
                }
            }
            return iA;
        } catch (IOException e16) {
            if (this.f226184j instanceof p) {
                j71.g.p(6, f(), "read cache error " + e16.toString(), null);
            } else {
                j71.g.p(6, f(), "read error " + e16.toString(), null);
            }
            h(e16);
            throw e16;
        }
    }

    @Override // g71.g
    public long available() {
        g71.g gVar = this.f226184j;
        if (gVar == null) {
            return 0L;
        }
        return gVar.available();
    }

    @Override // g71.g
    public long b(g71.i iVar) throws IOException {
        try {
            this.f226185k = iVar.f236481a;
            this.f226186l = iVar.f236486f;
            this.f226187m = iVar.f236487g;
            this.f226188n = iVar.f236485e;
            this.f226189o = iVar.f236483c;
            this.f226190p = iVar.f236484d;
            this.f226191q = iVar.f236488h;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = j();
            this.f226178d = d();
            this.f226175a = System.currentTimeMillis() - jCurrentTimeMillis;
            return j16;
        } catch (IOException e16) {
            if (this.f226184j instanceof p) {
                j71.g.p(6, f(), "open cache error " + e16.toString(), null);
            } else {
                j71.g.p(6, f(), "open error " + e16.toString(), null);
            }
            h(e16);
            if (!this.f226193s) {
                throw e16;
            }
            try {
                e();
            } catch (Exception e17) {
                j71.g.p(5, f(), "open, failed on closeCurrentSource, shouldn't be a problem", e17);
            }
            j71.g.p(6, f(), "open cache error, try reopen without cache", null);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j17 = j();
            this.f226178d = d();
            this.f226175a = System.currentTimeMillis() - jCurrentTimeMillis2;
            return j17;
        }
    }

    @Override // g71.g
    public h71.b c() {
        b bVar;
        h71.b bVar2;
        i iVar;
        g71.g gVar = this.f226184j;
        if (gVar == null) {
            return h71.b.f259553c;
        }
        if (gVar != this.f226180f || (bVar = this.f226179e) == null) {
            return gVar.c();
        }
        String str = this.f226188n;
        m mVar = (m) bVar;
        synchronized (mVar) {
            NavigableSet navigableSetC = mVar.c(str);
            bVar2 = (navigableSetC == null || (iVar = (i) navigableSetC.first()) == null || iVar.f226201g < 0) ? h71.b.f259553c : iVar.f226202h;
        }
        return bVar2;
    }

    @Override // g71.g
    public void close() throws IOException {
        try {
            e();
        } catch (IOException e16) {
            if (this.f226184j instanceof p) {
                j71.g.p(6, f(), "close cache error " + e16.toString(), null);
            } else {
                j71.g.p(6, f(), "close error " + e16.toString(), null);
            }
            h(e16);
            throw e16;
        }
    }

    @Override // g71.g
    public long d() {
        b bVar;
        i iVar;
        g71.g gVar = this.f226184j;
        if (gVar == null) {
            return -1L;
        }
        if (gVar != this.f226180f || (bVar = this.f226179e) == null) {
            return gVar.d();
        }
        String str = this.f226188n;
        m mVar = (m) bVar;
        synchronized (mVar) {
            NavigableSet navigableSetC = mVar.c(str);
            if (navigableSetC != null && (iVar = (i) navigableSetC.first()) != null) {
                long j16 = iVar.f226201g;
                if (j16 >= 0) {
                    return j16;
                }
            }
            return -1L;
        }
    }

    public final void e() {
        b bVar = this.f226179e;
        g71.g gVar = this.f226184j;
        if (gVar == null) {
            return;
        }
        boolean z16 = true;
        try {
            gVar.close();
            this.f226184j = null;
            i iVar = this.f226192r;
            if (iVar != null) {
                m mVar = (m) bVar;
                synchronized (mVar) {
                    if (iVar != mVar.f226214d.remove(iVar.f226198d)) {
                        z16 = false;
                    }
                    j71.a.a(z16);
                    mVar.notifyAll();
                }
                this.f226192r = null;
            }
        } catch (Throwable th6) {
            i iVar2 = this.f226192r;
            if (iVar2 != null) {
                m mVar2 = (m) bVar;
                synchronized (mVar2) {
                    if (iVar2 != mVar2.f226214d.remove(iVar2.f226198d)) {
                        z16 = false;
                    }
                    j71.a.a(z16);
                    mVar2.notifyAll();
                    this.f226192r = null;
                }
            }
            throw th6;
        }
    }

    public String f() {
        return this.f226196v + "CacheDataSource";
    }

    public g71.g g() {
        return this.f226182h;
    }

    public final void h(IOException iOException) {
        j71.g.p(3, f(), "handleBeforeThrow " + iOException + ", ignoreCacheOnError=true, currentDataSource=" + this.f226184j, null);
        if (this.f226184j == this.f226180f) {
            j71.g.p(4, f(), "handleBeforeThrow currentDataSource=" + this.f226184j + ", exception=" + iOException, null);
            this.f226193s = true;
        }
    }

    public final void i() {
        long j16;
        e eVar = this.f226183i;
        if (eVar != null) {
            if (this.f226191q == 90) {
                String str = this.f226187m;
                int i16 = this.f226176b;
                long j17 = this.f226177c;
                long j18 = this.f226178d;
                long j19 = this.f226194t;
                ((g71.k) eVar).getClass();
                j71.g.p(3, "DataSourceBuilder", String.format("downloadSizeAndDuration, uuid:%s, totalUpstreamBytesRead:%s, totalUpstreamReadCost:%s, totalLength:%s, totalCachedBytesRead:%s", str, Integer.valueOf(i16), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19)), null);
                if (e71.a.a().f219505n != null) {
                    e71.a.a().f219505n.getClass();
                }
            }
            this.f226176b = 0;
            this.f226177c = 0L;
            if (this.f226184j != this.f226180f || this.f226194t <= 0) {
                return;
            }
            e eVar2 = this.f226183i;
            m mVar = (m) this.f226179e;
            synchronized (mVar) {
                j16 = mVar.f226211a;
            }
            long j26 = this.f226194t;
            ((g71.k) eVar2).getClass();
            j71.g.p(3, "DataSourceBuilder", String.format("onCachedBytesRead, cacheSizeBytes:%s, cachedBytesRead:%s", Long.valueOf(j16), Long.valueOf(j26)), null);
            this.f226194t = 0L;
        }
    }

    public final long j() {
        i iVarD;
        g71.i iVar;
        try {
            if (this.f226193s) {
                iVarD = null;
            } else {
                b bVar = this.f226179e;
                String str = this.f226188n;
                long j16 = this.f226189o;
                m mVar = (m) bVar;
                synchronized (mVar) {
                    try {
                        i iVar2 = new i(str, j16, -1L, -1L, h71.b.f259553c, false, -1L, null);
                        synchronized (mVar) {
                            iVarD = mVar.d(iVar2);
                            if (!iVarD.f226203i) {
                                if (mVar.f226214d.containsKey(str)) {
                                    iVarD = null;
                                } else {
                                    mVar.f226214d.put(str, iVarD);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
            if (iVarD == null) {
                this.f226184j = this.f226182h;
                Uri uri = this.f226185k;
                long j17 = this.f226189o;
                iVar = new g71.i(uri, j17, j17, this.f226190p, this.f226188n, this.f226186l, this.f226187m, this.f226191q);
            } else if (iVarD.f226203i) {
                Uri uriB = i1.b(a3.f181960a, iVarD.f226204m);
                long j18 = this.f226189o;
                long j19 = j18 - iVarD.f226199e;
                long j26 = this.f226190p;
                if (j26 == -1) {
                    this.f226190p = iVarD.f226201g - j18;
                } else if (j26 > iVarD.f226201g - j18) {
                    j71.g.p(5, f(), "fix bytesRemaining, max=" + (iVarD.f226201g - this.f226189o) + " current=" + this.f226190p, null);
                    this.f226190p = iVarD.f226201g - this.f226189o;
                }
                iVar = new g71.i(uriB, this.f226189o, j19, Math.min(iVarD.f226200f - j19, this.f226190p), this.f226188n, this.f226186l, this.f226187m, this.f226191q);
                this.f226184j = this.f226180f;
            } else {
                this.f226192r = iVarD;
                long jMin = iVarD.f226200f;
                if (jMin == -1) {
                    jMin = this.f226190p;
                } else {
                    long j27 = this.f226190p;
                    if (j27 != -1) {
                        jMin = Math.min(jMin, j27);
                    }
                }
                long j28 = jMin;
                Uri uri2 = this.f226185k;
                long j29 = this.f226189o;
                iVar = new g71.i(uri2, j29, j29, j28, this.f226188n, this.f226186l, this.f226187m, this.f226191q);
                g71.g gVar = this.f226181g;
                if (gVar == null) {
                    gVar = this.f226182h;
                }
                this.f226184j = gVar;
            }
            long jB = this.f226184j.b(iVar);
            g71.g gVar2 = this.f226184j;
            if ((gVar2 instanceof y) && gVar2.d() != -1 && iVar.f236483c >= this.f226184j.d() - 1) {
                j71.g.p(6, f(), "read position out of bound", null);
            }
            if (this.f226190p == -1 && this.f226184j.d() != -1) {
                this.f226190p = this.f226184j.d() - this.f226189o;
                j71.g.p(4, f(), "init bytesRemaining " + this.f226190p + ", readPosition=" + this.f226189o + ", totalLength=" + this.f226184j.d(), null);
            }
            this.f226190p = Math.max(0L, Math.min(this.f226190p, d()));
            this.f226195u = false;
            return jB;
        } catch (InterruptedException e16) {
            throw new RuntimeException(e16);
        }
    }
}
