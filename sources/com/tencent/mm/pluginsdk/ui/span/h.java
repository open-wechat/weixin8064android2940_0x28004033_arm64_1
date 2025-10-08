package com.tencent.mm.pluginsdk.ui.span;

import com.tencent.mm.smiley.y1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f180745d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f180745d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f180745d;
        this.f180745d = i16 + 1;
        if (i16 == 0) {
            return y1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
