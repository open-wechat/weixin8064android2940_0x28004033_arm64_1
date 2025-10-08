package com.google.android.gms.common.data;

import com.google.android.gms.common.data.DataBufferObserver;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class DataBufferObserverSet implements DataBufferObserver, DataBufferObserver.Observable {
    private HashSet<DataBufferObserver> zzni = new HashSet<>();

    @Override // com.google.android.gms.common.data.DataBufferObserver.Observable
    public final void addObserver(DataBufferObserver dataBufferObserver) {
        this.zzni.add(dataBufferObserver);
    }

    public final void clear() {
        this.zzni.clear();
    }

    public final boolean hasObservers() {
        return !this.zzni.isEmpty();
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public final void onDataChanged() {
        Iterator<DataBufferObserver> it = this.zzni.iterator();
        while (it.hasNext()) {
            it.next().onDataChanged();
        }
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public final void onDataRangeChanged(int i16, int i17) {
        Iterator<DataBufferObserver> it = this.zzni.iterator();
        while (it.hasNext()) {
            it.next().onDataRangeChanged(i16, i17);
        }
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public final void onDataRangeInserted(int i16, int i17) {
        Iterator<DataBufferObserver> it = this.zzni.iterator();
        while (it.hasNext()) {
            it.next().onDataRangeInserted(i16, i17);
        }
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public final void onDataRangeMoved(int i16, int i17, int i18) {
        Iterator<DataBufferObserver> it = this.zzni.iterator();
        while (it.hasNext()) {
            it.next().onDataRangeMoved(i16, i17, i18);
        }
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public final void onDataRangeRemoved(int i16, int i17) {
        Iterator<DataBufferObserver> it = this.zzni.iterator();
        while (it.hasNext()) {
            it.next().onDataRangeRemoved(i16, i17);
        }
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver.Observable
    public final void removeObserver(DataBufferObserver dataBufferObserver) {
        this.zzni.remove(dataBufferObserver);
    }
}
