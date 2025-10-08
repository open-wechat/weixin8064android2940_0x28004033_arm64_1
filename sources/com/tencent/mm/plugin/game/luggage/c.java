package com.tencent.mm.plugin.game.luggage;

import java.util.Iterator;

/* loaded from: classes.dex */
public class c implements Iterable {
    public c(a aVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new b(this, null);
    }
}
