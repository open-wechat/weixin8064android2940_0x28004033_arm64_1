package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class ib implements Iterable {
    public ib(gb gbVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new hb(this, null);
    }
}
