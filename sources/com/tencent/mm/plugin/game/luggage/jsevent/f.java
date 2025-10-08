package com.tencent.mm.plugin.game.luggage.jsevent;

import java.util.Iterator;

/* loaded from: classes.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f131374d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f131374d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f131374d;
        this.f131374d = i16 + 1;
        if (i16 == 0) {
            return l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
