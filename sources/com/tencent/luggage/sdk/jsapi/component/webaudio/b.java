package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mm.plugin.appbrand.jsapi.audio.p3;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f29086d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f29086d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f29086d;
        this.f29086d = i16 + 1;
        if (i16 == 0) {
            return p3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
