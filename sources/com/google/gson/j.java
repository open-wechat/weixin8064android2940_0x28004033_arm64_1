package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class j extends k implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public final List f26457d = new ArrayList();

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof j) {
                if (((ArrayList) ((j) obj).f26457d).equals(this.f26457d)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((ArrayList) this.f26457d).hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return ((ArrayList) this.f26457d).iterator();
    }
}
