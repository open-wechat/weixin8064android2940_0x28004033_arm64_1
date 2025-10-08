package com.google.protobuf;

import java.util.Iterator;

/* loaded from: classes14.dex */
public abstract class v extends y {
    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new q(this);
    }
}
