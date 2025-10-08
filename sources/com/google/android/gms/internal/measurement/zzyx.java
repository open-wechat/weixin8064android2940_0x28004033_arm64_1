package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes11.dex */
final class zzyx implements Iterator {
    private final int limit;
    private int position = 0;
    private final /* synthetic */ zzyw zzbqz;

    public zzyx(zzyw zzywVar) {
        this.zzbqz = zzywVar;
        this.limit = zzywVar.size();
    }

    private final byte nextByte() {
        try {
            zzyw zzywVar = this.zzbqz;
            int i16 = this.position;
            this.position = i16 + 1;
            return zzywVar.zzae(i16);
        } catch (IndexOutOfBoundsException e16) {
            throw new NoSuchElementException(e16.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.position < this.limit;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return Byte.valueOf(nextByte());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
