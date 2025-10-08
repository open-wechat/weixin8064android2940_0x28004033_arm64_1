package com.google.android.gms.common.data;

/* loaded from: classes11.dex */
public interface DataBufferObserver {

    public interface Observable {
        void addObserver(DataBufferObserver dataBufferObserver);

        void removeObserver(DataBufferObserver dataBufferObserver);
    }

    void onDataChanged();

    void onDataRangeChanged(int i16, int i17);

    void onDataRangeInserted(int i16, int i17);

    void onDataRangeMoved(int i16, int i17, int i18);

    void onDataRangeRemoved(int i16, int i17);
}
