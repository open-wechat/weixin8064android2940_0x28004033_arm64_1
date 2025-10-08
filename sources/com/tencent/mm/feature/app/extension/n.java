package com.tencent.mm.feature.app.extension;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterable {
    public n(l lVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new m(this, null);
    }
}
