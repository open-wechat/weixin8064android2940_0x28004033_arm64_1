package com.google.android.gms.common.data;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public abstract class EntityBuffer<T> extends AbstractDataBuffer<T> {
    private boolean zzoa;
    private ArrayList<Integer> zzob;

    public EntityBuffer(DataHolder dataHolder) {
        super(dataHolder);
        this.zzoa = false;
    }

    private final void zzck() {
        synchronized (this) {
            if (!this.zzoa) {
                int count = this.mDataHolder.getCount();
                ArrayList<Integer> arrayList = new ArrayList<>();
                this.zzob = arrayList;
                if (count > 0) {
                    arrayList.add(0);
                    String primaryDataMarkerColumn = getPrimaryDataMarkerColumn();
                    String string = this.mDataHolder.getString(primaryDataMarkerColumn, 0, this.mDataHolder.getWindowIndex(0));
                    for (int i16 = 1; i16 < count; i16++) {
                        int windowIndex = this.mDataHolder.getWindowIndex(i16);
                        String string2 = this.mDataHolder.getString(primaryDataMarkerColumn, i16, windowIndex);
                        if (string2 == null) {
                            StringBuilder sb6 = new StringBuilder(String.valueOf(primaryDataMarkerColumn).length() + 78);
                            sb6.append("Missing value for markerColumn: ");
                            sb6.append(primaryDataMarkerColumn);
                            sb6.append(", at row: ");
                            sb6.append(i16);
                            sb6.append(", for window: ");
                            sb6.append(windowIndex);
                            throw new NullPointerException(sb6.toString());
                        }
                        if (!string2.equals(string)) {
                            this.zzob.add(Integer.valueOf(i16));
                            string = string2;
                        }
                    }
                }
                this.zzoa = true;
            }
        }
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public final T get(int i16) {
        zzck();
        return getEntry(zzi(i16), getChildCount(i16));
    }

    public int getChildCount(int i16) {
        if (i16 < 0 || i16 == this.zzob.size()) {
            return 0;
        }
        int count = (i16 == this.zzob.size() - 1 ? this.mDataHolder.getCount() : this.zzob.get(i16 + 1).intValue()) - this.zzob.get(i16).intValue();
        if (count == 1) {
            int iZzi = zzi(i16);
            int windowIndex = this.mDataHolder.getWindowIndex(iZzi);
            String childDataMarkerColumn = getChildDataMarkerColumn();
            if (childDataMarkerColumn != null && this.mDataHolder.getString(childDataMarkerColumn, iZzi, windowIndex) == null) {
                return 0;
            }
        }
        return count;
    }

    public String getChildDataMarkerColumn() {
        return null;
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public int getCount() {
        zzck();
        return this.zzob.size();
    }

    public abstract T getEntry(int i16, int i17);

    public abstract String getPrimaryDataMarkerColumn();

    public final int zzi(int i16) {
        if (i16 >= 0 && i16 < this.zzob.size()) {
            return this.zzob.get(i16).intValue();
        }
        StringBuilder sb6 = new StringBuilder(53);
        sb6.append("Position ");
        sb6.append(i16);
        sb6.append(" is out of bounds for this buffer");
        throw new IllegalArgumentException(sb6.toString());
    }
}
