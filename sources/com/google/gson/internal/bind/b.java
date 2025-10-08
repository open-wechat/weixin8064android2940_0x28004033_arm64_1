package com.google.gson.internal.bind;

import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.p;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class b extends za.d {

    /* renamed from: t, reason: collision with root package name */
    public static final Writer f26386t = new a();

    /* renamed from: u, reason: collision with root package name */
    public static final p f26387u = new p("closed");

    /* renamed from: q, reason: collision with root package name */
    public final List f26388q;

    /* renamed from: r, reason: collision with root package name */
    public String f26389r;

    /* renamed from: s, reason: collision with root package name */
    public k f26390s;

    public b() {
        super(f26386t);
        this.f26388q = new ArrayList();
        this.f26390s = m.f26458d;
    }

    @Override // za.d
    public za.d A(String str) {
        if (str == null) {
            E(m.f26458d);
            return this;
        }
        E(new p(str));
        return this;
    }

    @Override // za.d
    public za.d B(boolean z16) {
        E(new p(Boolean.valueOf(z16)));
        return this;
    }

    public final k D() {
        return (k) ((ArrayList) this.f26388q).get(((ArrayList) r0).size() - 1);
    }

    public final void E(k kVar) {
        if (this.f26389r != null) {
            kVar.getClass();
            if (!(kVar instanceof m) || this.f443025n) {
                n nVar = (n) D();
                String str = this.f26389r;
                nVar.getClass();
                nVar.f26459d.put(str, kVar);
            }
            this.f26389r = null;
            return;
        }
        if (((ArrayList) this.f26388q).isEmpty()) {
            this.f26390s = kVar;
            return;
        }
        k kVarD = D();
        if (!(kVarD instanceof j)) {
            throw new IllegalStateException();
        }
        j jVar = (j) kVarD;
        jVar.getClass();
        if (kVar == null) {
            kVar = m.f26458d;
        }
        ((ArrayList) jVar.f26457d).add(kVar);
    }

    @Override // za.d
    public za.d b() {
        j jVar = new j();
        E(jVar);
        ((ArrayList) this.f26388q).add(jVar);
        return this;
    }

    @Override // za.d
    public za.d c() {
        n nVar = new n();
        E(nVar);
        ((ArrayList) this.f26388q).add(nVar);
        return this;
    }

    @Override // za.d, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        List list = this.f26388q;
        if (!((ArrayList) list).isEmpty()) {
            throw new IOException("Incomplete document");
        }
        ((ArrayList) list).add(f26387u);
    }

    @Override // za.d, java.io.Flushable
    public void flush() {
    }

    @Override // za.d
    public za.d i() {
        List list = this.f26388q;
        if (((ArrayList) list).isEmpty() || this.f26389r != null) {
            throw new IllegalStateException();
        }
        if (!(D() instanceof j)) {
            throw new IllegalStateException();
        }
        ((ArrayList) list).remove(((ArrayList) list).size() - 1);
        return this;
    }

    @Override // za.d
    public za.d j() {
        List list = this.f26388q;
        if (((ArrayList) list).isEmpty() || this.f26389r != null) {
            throw new IllegalStateException();
        }
        if (!(D() instanceof n)) {
            throw new IllegalStateException();
        }
        ((ArrayList) list).remove(((ArrayList) list).size() - 1);
        return this;
    }

    @Override // za.d
    public za.d k(String str) {
        if (((ArrayList) this.f26388q).isEmpty() || this.f26389r != null) {
            throw new IllegalStateException();
        }
        if (!(D() instanceof n)) {
            throw new IllegalStateException();
        }
        this.f26389r = str;
        return this;
    }

    @Override // za.d
    public za.d q() {
        E(m.f26458d);
        return this;
    }

    @Override // za.d
    public za.d v(long j16) {
        E(new p(Long.valueOf(j16)));
        return this;
    }

    @Override // za.d
    public za.d y(Boolean bool) {
        if (bool == null) {
            E(m.f26458d);
            return this;
        }
        E(new p(bool));
        return this;
    }

    @Override // za.d
    public za.d z(Number number) {
        if (number == null) {
            E(m.f26458d);
            return this;
        }
        if (!this.f443022h) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        E(new p(number));
        return this;
    }
}
