package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83694d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83694d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83694d;
        this.f83694d = i16 + 1;
        if (i16 == 0) {
            return u0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
