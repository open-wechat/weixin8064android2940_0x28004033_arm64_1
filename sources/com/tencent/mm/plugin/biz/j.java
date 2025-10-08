package com.tencent.mm.plugin.biz;

import java.util.Iterator;

/* loaded from: classes.dex */
public class j implements Iterable {
    public j(h hVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new i(this, null);
    }
}
