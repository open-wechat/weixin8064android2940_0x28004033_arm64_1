package uj5;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public class u0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f373528d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f373529e;

    /* renamed from: f, reason: collision with root package name */
    public Iterator f373530f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w0 f373531g;

    public u0(w0 w0Var, p0 p0Var) {
        this.f373531g = w0Var;
    }

    public final Iterator a() {
        if (this.f373530f == null) {
            this.f373530f = this.f373531g.f373536f.entrySet().iterator();
        }
        return this.f373530f;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f373528d + 1 < this.f373531g.f373535e.size() || a().hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        this.f373529e = true;
        int i16 = this.f373528d + 1;
        this.f373528d = i16;
        w0 w0Var = this.f373531g;
        return i16 < w0Var.f373535e.size() ? (Map.Entry) w0Var.f373535e.get(this.f373528d) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f373529e) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f373529e = false;
        int i16 = w0.f373533i;
        w0 w0Var = this.f373531g;
        w0Var.b();
        if (this.f373528d >= w0Var.f373535e.size()) {
            a().remove();
            return;
        }
        int i17 = this.f373528d;
        this.f373528d = i17 - 1;
        w0Var.f(i17);
    }
}
