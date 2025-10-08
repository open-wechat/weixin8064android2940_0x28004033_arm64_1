package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* loaded from: classes11.dex */
final class zzes implements Iterator<String> {
    private Iterator<String> zzafz;
    private final /* synthetic */ zzer zzaga;

    public zzes(zzer zzerVar) {
        this.zzaga = zzerVar;
        this.zzafz = zzerVar.zzafy.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzafz.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.zzafz.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
