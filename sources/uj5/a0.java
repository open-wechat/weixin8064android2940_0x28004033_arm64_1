package uj5;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class a0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f373438d;

    public a0(Iterator it) {
        this.f373438d = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f373438d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Map.Entry entry = (Map.Entry) this.f373438d.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f373438d.remove();
    }
}
