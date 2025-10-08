package i9;

import android.net.Uri;
import h9.l0;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class h implements h9.k {

    /* renamed from: a, reason: collision with root package name */
    public final c f268413a;

    /* renamed from: b, reason: collision with root package name */
    public final h9.k f268414b;

    /* renamed from: c, reason: collision with root package name */
    public final h9.k f268415c;

    /* renamed from: d, reason: collision with root package name */
    public final h9.k f268416d;

    /* renamed from: e, reason: collision with root package name */
    public final g f268417e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f268418f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f268419g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f268420h;

    /* renamed from: i, reason: collision with root package name */
    public h9.k f268421i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f268422j;

    /* renamed from: k, reason: collision with root package name */
    public Uri f268423k;

    /* renamed from: l, reason: collision with root package name */
    public int f268424l;

    /* renamed from: m, reason: collision with root package name */
    public String f268425m;

    /* renamed from: n, reason: collision with root package name */
    public long f268426n;

    /* renamed from: o, reason: collision with root package name */
    public long f268427o;

    /* renamed from: p, reason: collision with root package name */
    public k f268428p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f268429q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f268430r;

    /* renamed from: s, reason: collision with root package name */
    public long f268431s;

    public h(c cVar, h9.k kVar, h9.k kVar2, h9.i iVar, int i16, g gVar) {
        this.f268413a = cVar;
        this.f268414b = kVar2;
        this.f268418f = (i16 & 1) != 0;
        this.f268419g = (i16 & 2) != 0;
        this.f268420h = (i16 & 4) != 0;
        this.f268416d = kVar;
        if (iVar != null) {
            this.f268415c = new l0(kVar, iVar);
        } else {
            this.f268415c = null;
        }
        this.f268417e = gVar;
    }

    @Override // h9.k
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        h9.k kVar = this.f268414b;
        if (i17 == 0) {
            return 0;
        }
        if (this.f268427o == 0) {
            return -1;
        }
        try {
            int iA = this.f268421i.a(bArr, i16, i17);
            if (iA >= 0) {
                if (this.f268421i == kVar) {
                    this.f268431s += iA;
                }
                long j16 = iA;
                this.f268426n += j16;
                long j17 = this.f268427o;
                if (j17 != -1) {
                    this.f268427o = j17 - j16;
                }
            } else {
                if (this.f268422j) {
                    long j18 = this.f268426n;
                    if (this.f268421i == this.f268415c) {
                        this.f268413a.f(this.f268425m, j18);
                    }
                    this.f268427o = 0L;
                }
                c();
                long j19 = this.f268427o;
                if ((j19 > 0 || j19 == -1) && d(false)) {
                    return a(bArr, i16, i17);
                }
            }
            return iA;
        } catch (IOException e16) {
            if (this.f268421i == kVar || (e16 instanceof a)) {
                this.f268429q = true;
            }
            throw e16;
        }
    }

    @Override // h9.k
    public long b(h9.n nVar) throws IOException {
        try {
            Uri uri = nVar.f259990a;
            long j16 = nVar.f259993d;
            this.f268423k = uri;
            this.f268424l = nVar.f259996g;
            String string = nVar.f259995f;
            if (string == null) {
                string = uri.toString();
            }
            this.f268425m = string;
            this.f268426n = j16;
            boolean z16 = this.f268419g;
            long j17 = nVar.f259994e;
            boolean z17 = (z16 && this.f268429q) || (j17 == -1 && this.f268420h);
            this.f268430r = z17;
            if (j17 != -1 || z17) {
                this.f268427o = j17;
            } else {
                long jB = this.f268413a.b(string);
                this.f268427o = jB;
                if (jB != -1) {
                    long j18 = jB - j16;
                    this.f268427o = j18;
                    if (j18 <= 0) {
                        throw new h9.l(0);
                    }
                }
            }
            d(true);
            return this.f268427o;
        } catch (IOException e16) {
            if (this.f268421i == this.f268414b || (e16 instanceof a)) {
                this.f268429q = true;
            }
            throw e16;
        }
    }

    public final void c() {
        c cVar = this.f268413a;
        h9.k kVar = this.f268421i;
        if (kVar == null) {
            return;
        }
        try {
            kVar.close();
            this.f268421i = null;
            this.f268422j = false;
        } finally {
            k kVar2 = this.f268428p;
            if (kVar2 != null) {
                cVar.a(kVar2);
                this.f268428p = null;
            }
        }
    }

    @Override // h9.k
    public void close() throws IOException {
        this.f268423k = null;
        if (this.f268417e != null && this.f268431s > 0) {
            this.f268413a.h();
            this.f268431s = 0L;
        }
        try {
            c();
        } catch (IOException e16) {
            if (this.f268421i == this.f268414b || (e16 instanceof a)) {
                this.f268429q = true;
            }
            throw e16;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|(1:4)(2:5|(2:67|7)(1:11))|12|(1:14)(2:16|(3:18|(1:20)(1:21)|22)(14:23|(1:25)(1:26)|(1:28)(2:29|(1:31))|32|(1:34)(1:35)|36|(1:38)(1:39)|40|69|41|42|58|(2:62|(1:64))|65))|15|36|(0)(0)|40|69|41|42|58|(3:60|62|(0))|65|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cc, code lost:
    
        if (r25 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d2, code lost:
    
        r6 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d7, code lost:
    
        if ((r6 instanceof h9.l) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e1, code lost:
    
        r6 = r6.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e6, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e7, code lost:
    
        if (r2 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e9, code lost:
    
        r9 = 0;
        r23 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0104, code lost:
    
        throw r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(boolean r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i9.h.d(boolean):boolean");
    }

    @Override // h9.k
    public Uri getUri() {
        h9.k kVar = this.f268421i;
        return kVar == this.f268416d ? kVar.getUri() : this.f268423k;
    }
}
