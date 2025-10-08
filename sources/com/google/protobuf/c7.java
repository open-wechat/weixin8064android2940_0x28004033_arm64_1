package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public class c7 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f26600d;

    public c7(Iterator it) {
        this.f26600d = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f26600d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Map.Entry entry = (Map.Entry) this.f26600d.next();
        return entry.getValue() instanceof d7 ? new b7(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f26600d.remove();
    }
}
