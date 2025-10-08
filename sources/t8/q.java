package t8;

import android.net.Uri;

/* loaded from: classes15.dex */
public final class q implements h9.e0 {

    /* renamed from: a */
    public final Uri f362207a;

    /* renamed from: b */
    public final h9.k f362208b;

    /* renamed from: c */
    public final r f362209c;

    /* renamed from: d */
    public final j9.g f362210d;

    /* renamed from: e */
    public final g8.k f362211e;

    /* renamed from: f */
    public volatile boolean f362212f;

    /* renamed from: g */
    public boolean f362213g;

    /* renamed from: h */
    public long f362214h;

    /* renamed from: i */
    public long f362215i;

    /* renamed from: j */
    public final /* synthetic */ u f362216j;

    public q(u uVar, Uri uri, h9.k kVar, r rVar, j9.g gVar) {
        this.f362216j = uVar;
        uri.getClass();
        this.f362207a = uri;
        kVar.getClass();
        this.f362208b = kVar;
        rVar.getClass();
        this.f362209c = rVar;
        this.f362210d = gVar;
        this.f362211e = new g8.k();
        this.f362213g = true;
        this.f362215i = -1L;
    }

    @Override // h9.e0
    public void a() throws Throwable {
        g8.b bVar;
        long j16;
        h9.k kVar;
        int iA = 0;
        while (iA == 0 && !this.f362212f) {
            try {
                j16 = this.f362211e.f236675a;
                long jB = this.f362208b.b(new h9.n(this.f362207a, j16, -1L, this.f362216j.f362234n));
                this.f362215i = jB;
                if (jB != -1) {
                    this.f362215i = jB + j16;
                }
                kVar = this.f362208b;
                bVar = new g8.b(kVar, j16, this.f362215i);
            } catch (Throwable th6) {
                th = th6;
                bVar = null;
            }
            try {
                g8.e eVarA = this.f362209c.a(bVar, kVar.getUri());
                if (this.f362213g) {
                    eVarA.seek(j16, this.f362214h);
                    this.f362213g = false;
                }
                while (iA == 0 && !this.f362212f) {
                    j9.g gVar = this.f362210d;
                    synchronized (gVar) {
                        while (!gVar.f278593a) {
                            gVar.wait();
                        }
                    }
                    iA = eVarA.a(bVar, this.f362211e);
                    long j17 = bVar.f236653c;
                    if (j17 > this.f362216j.f362235o + j16) {
                        j9.g gVar2 = this.f362210d;
                        synchronized (gVar2) {
                            gVar2.f278593a = false;
                        }
                        u uVar = this.f362216j;
                        uVar.f362241u.post(uVar.f362240t);
                        j16 = j17;
                    }
                }
                if (iA == 1) {
                    iA = 0;
                } else {
                    this.f362211e.f236675a = bVar.f236653c;
                }
                j9.d0.d(this.f362208b);
            } catch (Throwable th7) {
                th = th7;
                if (iA != 1 && bVar != null) {
                    this.f362211e.f236675a = bVar.f236653c;
                }
                j9.d0.d(this.f362208b);
                throw th;
            }
        }
    }

    @Override // h9.e0
    public boolean b() {
        return this.f362212f;
    }

    @Override // h9.e0
    public void c() {
        this.f362212f = true;
    }
}
