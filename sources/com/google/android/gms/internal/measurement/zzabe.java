package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
final class zzabe implements Iterator {
    private int pos;
    private final /* synthetic */ zzaay zzbuf;
    private boolean zzbug;
    private Iterator zzbuh;

    private zzabe(zzaay zzaayVar) {
        this.zzbuf = zzaayVar;
        this.pos = -1;
    }

    private final Iterator zzup() {
        if (this.zzbuh == null) {
            this.zzbuh = this.zzbuf.zzbtz.entrySet().iterator();
        }
        return this.zzbuh;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.pos + 1 < this.zzbuf.zzbty.size() || (!this.zzbuf.zzbtz.isEmpty() && zzup().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.zzbug = true;
        int i16 = this.pos + 1;
        this.pos = i16;
        return (Map.Entry) (i16 < this.zzbuf.zzbty.size() ? this.zzbuf.zzbty.get(this.pos) : zzup().next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzbug) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzbug = false;
        this.zzbuf.zzul();
        if (this.pos >= this.zzbuf.zzbty.size()) {
            zzup().remove();
            return;
        }
        zzaay zzaayVar = this.zzbuf;
        int i16 = this.pos;
        this.pos = i16 - 1;
        zzaayVar.zzai(i16);
    }

    public /* synthetic */ zzabe(zzaay zzaayVar, zzaaz zzaazVar) {
        this(zzaayVar);
    }
}
