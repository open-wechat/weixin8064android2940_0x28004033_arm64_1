package vk5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes10.dex */
public final class e0 implements Iterator, ei5.a {

    /* renamed from: d */
    public final Iterator f384111d;

    /* renamed from: e */
    public int f384112e = -1;

    /* renamed from: f */
    public Object f384113f;

    /* renamed from: g */
    public final /* synthetic */ f0 f384114g;

    public e0(f0 f0Var) {
        this.f384114g = f0Var;
        this.f384111d = f0Var.f384119a.iterator();
    }

    public final void b() {
        Iterator it = this.f384111d;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) this.f384114g.f384120b.invoke(next)).booleanValue()) {
                this.f384112e = 1;
                this.f384113f = next;
                return;
            }
        }
        this.f384112e = 0;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f384112e == -1) {
            b();
        }
        return this.f384112e == 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f384112e == -1) {
            b();
        }
        if (this.f384112e == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f384113f;
        this.f384113f = null;
        this.f384112e = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
