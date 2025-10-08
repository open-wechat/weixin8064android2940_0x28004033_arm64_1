package com.tencent.mm.modelbase;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterable {
    public z(x xVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new y(this, null);
    }
}
