package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes.dex */
public class mb implements Iterable {
    public mb(kb kbVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new lb(this, null);
    }
}
