package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class p9 implements b {

    /* renamed from: a, reason: collision with root package name */
    public b f27025a;

    /* renamed from: b, reason: collision with root package name */
    public List f27026b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f27027c;

    /* renamed from: d, reason: collision with root package name */
    public List f27028d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f27029e;

    /* renamed from: f, reason: collision with root package name */
    public n9 f27030f;

    /* renamed from: g, reason: collision with root package name */
    public m9 f27031g;

    /* renamed from: h, reason: collision with root package name */
    public o9 f27032h;

    public p9(List list, boolean z16, b bVar, boolean z17) {
        this.f27026b = list;
        this.f27027c = z16;
        this.f27025a = bVar;
        this.f27029e = z17;
    }

    @Override // com.google.protobuf.b
    public void a() {
        q();
    }

    public p9 b(Iterable iterable) {
        int size;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            Charset charset = w6.f27264a;
            cVar.getClass();
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.isEmpty()) {
                return this;
            }
            size = collection.size();
        } else {
            size = -1;
        }
        j();
        if (size >= 0) {
            List list = this.f27026b;
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            }
        }
        Iterator it5 = iterable.iterator();
        while (it5.hasNext()) {
            f((c) it5.next());
        }
        q();
        o();
        return this;
    }

    public a c(int i16, c cVar) {
        j();
        i();
        t9 t9Var = new t9(cVar, this, this.f27029e);
        this.f27026b.add(i16, null);
        ((ArrayList) this.f27028d).add(i16, t9Var);
        q();
        o();
        return t9Var.d();
    }

    public a d(c cVar) {
        j();
        i();
        t9 t9Var = new t9(cVar, this, this.f27029e);
        this.f27026b.add(null);
        ((ArrayList) this.f27028d).add(t9Var);
        q();
        o();
        return t9Var.d();
    }

    public p9 e(int i16, c cVar) {
        Charset charset = w6.f27264a;
        cVar.getClass();
        j();
        this.f27026b.add(i16, cVar);
        List list = this.f27028d;
        if (list != null) {
            ((ArrayList) list).add(i16, null);
        }
        q();
        o();
        return this;
    }

    public p9 f(c cVar) {
        Charset charset = w6.f27264a;
        cVar.getClass();
        j();
        this.f27026b.add(cVar);
        List list = this.f27028d;
        if (list != null) {
            ((ArrayList) list).add(null);
        }
        q();
        o();
        return this;
    }

    public List g() {
        boolean z16;
        this.f27029e = true;
        boolean z17 = this.f27027c;
        if (!z17 && this.f27028d == null) {
            return this.f27026b;
        }
        if (!z17) {
            int i16 = 0;
            while (true) {
                if (i16 >= this.f27026b.size()) {
                    z16 = true;
                    break;
                }
                k8 k8Var = (k8) this.f27026b.get(i16);
                t9 t9Var = (t9) this.f27028d.get(i16);
                if (t9Var != null && t9Var.b() != k8Var) {
                    z16 = false;
                    break;
                }
                i16++;
            }
            if (z16) {
                return this.f27026b;
            }
        }
        j();
        for (int i17 = 0; i17 < this.f27026b.size(); i17++) {
            this.f27026b.set(i17, m(i17, true));
        }
        List listUnmodifiableList = Collections.unmodifiableList(this.f27026b);
        this.f27026b = listUnmodifiableList;
        this.f27027c = false;
        return listUnmodifiableList;
    }

    public void h() {
        this.f27026b = Collections.emptyList();
        this.f27027c = false;
        List<t9> list = this.f27028d;
        if (list != null) {
            for (t9 t9Var : list) {
                if (t9Var != null) {
                    t9Var.f27170a = null;
                }
            }
            this.f27028d = null;
        }
        q();
        o();
    }

    public final void i() {
        if (this.f27028d == null) {
            this.f27028d = new ArrayList(this.f27026b.size());
            for (int i16 = 0; i16 < this.f27026b.size(); i16++) {
                this.f27028d.add(null);
            }
        }
    }

    public final void j() {
        if (this.f27027c) {
            return;
        }
        this.f27026b = new ArrayList(this.f27026b);
        this.f27027c = true;
    }

    public a k(int i16) {
        i();
        t9 t9Var = (t9) ((ArrayList) this.f27028d).get(i16);
        if (t9Var == null) {
            t9 t9Var2 = new t9((c) this.f27026b.get(i16), this, this.f27029e);
            ((ArrayList) this.f27028d).set(i16, t9Var2);
            t9Var = t9Var2;
        }
        return t9Var.d();
    }

    public int l() {
        return this.f27026b.size();
    }

    public final c m(int i16, boolean z16) {
        t9 t9Var;
        List list = this.f27028d;
        if (list != null && (t9Var = (t9) list.get(i16)) != null) {
            return z16 ? t9Var.b() : t9Var.e();
        }
        return (c) this.f27026b.get(i16);
    }

    public r8 n(int i16) {
        t9 t9Var;
        List list = this.f27028d;
        if (list != null && (t9Var = (t9) list.get(i16)) != null) {
            return t9Var.f();
        }
        return (r8) this.f27026b.get(i16);
    }

    public final void o() {
        n9 n9Var = this.f27030f;
        if (n9Var != null) {
            n9Var.d();
        }
        m9 m9Var = this.f27031g;
        if (m9Var != null) {
            m9Var.d();
        }
        o9 o9Var = this.f27032h;
        if (o9Var != null) {
            o9Var.d();
        }
    }

    public boolean p() {
        return this.f27026b.isEmpty();
    }

    public final void q() {
        b bVar;
        if (!this.f27029e || (bVar = this.f27025a) == null) {
            return;
        }
        bVar.a();
        this.f27029e = false;
    }

    public void r(int i16) {
        t9 t9Var;
        j();
        this.f27026b.remove(i16);
        List list = this.f27028d;
        if (list != null && (t9Var = (t9) list.remove(i16)) != null) {
            t9Var.f27170a = null;
        }
        q();
        o();
    }

    public p9 s(int i16, c cVar) {
        t9 t9Var;
        Charset charset = w6.f27264a;
        cVar.getClass();
        j();
        this.f27026b.set(i16, cVar);
        List list = this.f27028d;
        if (list != null && (t9Var = (t9) ((ArrayList) list).set(i16, null)) != null) {
            t9Var.f27170a = null;
        }
        q();
        o();
        return this;
    }
}
