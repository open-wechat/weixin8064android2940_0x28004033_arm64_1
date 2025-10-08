package com.tencent.mm.pluginsdk.res.downloader.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f179368d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f179368d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f179368d;
        this.f179368d = i16 + 1;
        if (i16 == 0) {
            return f0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
