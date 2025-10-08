package com.tencent.mm.plugin.game.luggage;

import java.util.Iterator;

/* loaded from: classes.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f131128d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f131128d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f131128d;
        this.f131128d = i16 + 1;
        if (i16 == 0) {
            return b0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
