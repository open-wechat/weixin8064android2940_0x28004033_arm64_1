package rn5;

import com.tencent.wcdb.core.Database;

/* loaded from: classes14.dex */
public abstract class r implements m, s {

    /* renamed from: d */
    public final wn5.o f347602d;

    /* renamed from: e */
    public final r f347603e;

    /* renamed from: f */
    public n f347604f;

    /* renamed from: g */
    public long f347605g;

    public r() {
        this(null, false);
    }

    @Override // rn5.s
    public final boolean b() {
        return this.f347602d.f394052e;
    }

    @Override // rn5.s
    public final void c() {
        this.f347602d.c();
    }

    public final void e(s sVar) {
        this.f347602d.a(sVar);
    }

    public void f() {
    }

    public final void g(long j16) {
        if (j16 < 0) {
            throw new IllegalArgumentException("number requested cannot be negative: " + j16);
        }
        synchronized (this) {
            n nVar = this.f347604f;
            if (nVar != null) {
                nVar.d(j16);
                return;
            }
            long j17 = this.f347605g;
            if (j17 == Long.MIN_VALUE) {
                this.f347605g = j16;
            } else {
                long j18 = j17 + j16;
                if (j18 < 0) {
                    this.f347605g = Database.DictDefaultMatchValue;
                } else {
                    this.f347605g = j18;
                }
            }
        }
    }

    public void h(n nVar) {
        long j16;
        r rVar;
        boolean z16;
        synchronized (this) {
            j16 = this.f347605g;
            this.f347604f = nVar;
            rVar = this.f347603e;
            z16 = rVar != null && j16 == Long.MIN_VALUE;
        }
        if (z16) {
            rVar.h(nVar);
        } else if (j16 == Long.MIN_VALUE) {
            nVar.d(Database.DictDefaultMatchValue);
        } else {
            nVar.d(j16);
        }
    }

    public r(r rVar, boolean z16) {
        this.f347605g = Long.MIN_VALUE;
        this.f347603e = rVar;
        this.f347602d = (!z16 || rVar == null) ? new wn5.o() : rVar.f347602d;
    }
}
