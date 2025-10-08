package t0;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
public final class k implements Iterator, Map.Entry {

    /* renamed from: d, reason: collision with root package name */
    public int f360060d;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f360063g;

    /* renamed from: f, reason: collision with root package name */
    public boolean f360062f = false;

    /* renamed from: e, reason: collision with root package name */
    public int f360061e = -1;

    public k(m mVar) {
        this.f360063g = mVar;
        this.f360060d = mVar.d() - 1;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!this.f360062f) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i16 = this.f360061e;
        m mVar = this.f360063g;
        Object objB = mVar.b(i16, 0);
        if (!(key == objB || (key != null && key.equals(objB)))) {
            return false;
        }
        Object value = entry.getValue();
        Object objB2 = mVar.b(this.f360061e, 1);
        return value == objB2 || (value != null && value.equals(objB2));
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        if (!this.f360062f) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f360063g.b(this.f360061e, 0);
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        if (!this.f360062f) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f360063g.b(this.f360061e, 1);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f360061e < this.f360060d;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        if (!this.f360062f) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i16 = this.f360061e;
        m mVar = this.f360063g;
        Object objB = mVar.b(i16, 0);
        Object objB2 = mVar.b(this.f360061e, 1);
        return (objB == null ? 0 : objB.hashCode()) ^ (objB2 != null ? objB2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f360061e++;
        this.f360062f = true;
        return this;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f360062f) {
            throw new IllegalStateException();
        }
        this.f360063g.h(this.f360061e);
        this.f360061e--;
        this.f360060d--;
        this.f360062f = false;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        if (this.f360062f) {
            return this.f360063g.i(this.f360061e, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public String toString() {
        return getKey() + "=" + getValue();
    }
}
