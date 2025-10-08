package vk5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public final class f implements Iterator, ei5.a {

    /* renamed from: d */
    public final Iterator f384115d;

    /* renamed from: e */
    public int f384116e = -1;

    /* renamed from: f */
    public Object f384117f;

    /* renamed from: g */
    public final /* synthetic */ g f384118g;

    public f(g gVar) {
        this.f384118g = gVar;
        this.f384115d = gVar.f384121a.iterator();
    }

    public final void b() {
        Object next;
        g gVar;
        do {
            Iterator it = this.f384115d;
            if (!it.hasNext()) {
                this.f384116e = 0;
                return;
            } else {
                next = it.next();
                gVar = this.f384118g;
            }
        } while (((Boolean) gVar.f384123c.invoke(next)).booleanValue() != gVar.f384122b);
        this.f384117f = next;
        this.f384116e = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f384116e == -1) {
            b();
        }
        return this.f384116e == 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f384116e == -1) {
            b();
        }
        if (this.f384116e == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f384117f;
        this.f384117f = null;
        this.f384116e = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
