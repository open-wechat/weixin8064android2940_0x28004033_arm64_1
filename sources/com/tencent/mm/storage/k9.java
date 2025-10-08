package com.tencent.mm.storage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes7.dex */
public class k9 extends ug0.k {
    @Override // jt4.a
    public Set A3() {
        Object[] objArr = {new l9()};
        HashSet hashSet = new HashSet(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        if (hashSet.add(obj)) {
            return Collections.unmodifiableSet(hashSet);
        }
        throw new IllegalArgumentException("duplicate element: " + obj);
    }

    @Override // ug0.k
    public boolean D3() {
        return false;
    }
}
