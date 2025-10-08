package com.google.android.gms.common.data;

import android.text.TextUtils;
import com.google.android.gms.common.data.DataBufferObserver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes11.dex */
public final class ExclusionFilteredDataBuffer<T> extends FilteredDataBuffer<T> implements DataBufferObserver.Observable, ExclusionFilterable {
    private AbstractDataBuffer<T> zzoc;
    private final String zzod;
    private final HashSet<Integer> zzoe;
    private DataBufferObserverSet zzof;

    public ExclusionFilteredDataBuffer(AbstractDataBuffer<T> abstractDataBuffer, String str) {
        super(abstractDataBuffer);
        this.zzoe = new HashSet<>();
        this.zzoc = abstractDataBuffer;
        this.zzod = str;
        this.zzof = new DataBufferObserverSet();
    }

    private final ArrayList<Integer> zza(String str, ArrayList<Integer> arrayList) {
        int i16;
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractDataBuffer<T> abstractDataBuffer = this.zzoc;
        DataHolder dataHolder = abstractDataBuffer.mDataHolder;
        String str2 = this.zzod;
        boolean z16 = abstractDataBuffer instanceof EntityBuffer;
        int count = abstractDataBuffer.getCount();
        int i17 = 0;
        int i18 = 0;
        while (i17 < count) {
            int iZzi = z16 ? ((EntityBuffer) this.zzoc).zzi(i17) : i17;
            String string = dataHolder.getString(str2, iZzi, dataHolder.getWindowIndex(iZzi));
            if (arrayList == null) {
                i16 = i18;
            } else if (this.zzoe.contains(Integer.valueOf(i17))) {
                i16 = i18;
                i18 = (-i18) - 1;
            } else {
                i16 = i18 + 1;
            }
            if (!TextUtils.isEmpty(string) && string.equals(str)) {
                arrayList2.add(Integer.valueOf(i17));
                if (arrayList != null) {
                    arrayList.add(Integer.valueOf(i18));
                }
            }
            i17++;
            i18 = i16;
        }
        return arrayList2;
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver.Observable
    public final void addObserver(DataBufferObserver dataBufferObserver) {
        this.zzof.addObserver(dataBufferObserver);
    }

    @Override // com.google.android.gms.common.data.ExclusionFilterable
    public final void clearFilters() {
        if (!this.zzof.hasObservers()) {
            this.zzoe.clear();
            return;
        }
        int size = this.zzoe.size();
        Integer[] numArr = (Integer[]) this.zzoe.toArray(new Integer[size]);
        Arrays.sort(numArr);
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < size; i18++) {
            int iIntValue = numArr[i18].intValue();
            this.zzoe.remove(Integer.valueOf(iIntValue));
            if (i16 == 0) {
                i17 = iIntValue;
                i16 = 1;
            } else if (iIntValue == i17 + i16) {
                i16++;
            } else {
                this.zzof.onDataRangeRemoved(i17, i16);
                i17 = iIntValue;
                i16 = 1;
            }
        }
        if (i16 > 0) {
            this.zzof.onDataRangeRemoved(i17, i16);
        }
    }

    @Override // com.google.android.gms.common.data.FilteredDataBuffer
    public final int computeRealPosition(int i16) {
        if (this.zzoe.isEmpty()) {
            return i16;
        }
        if (i16 < 0 || i16 >= getCount()) {
            StringBuilder sb6 = new StringBuilder(53);
            sb6.append("Position ");
            sb6.append(i16);
            sb6.append(" is out of bounds for this buffer");
            throw new IllegalArgumentException(sb6.toString());
        }
        int count = this.mDataBuffer.getCount();
        int i17 = 0;
        for (int i18 = 0; i18 < count; i18++) {
            if (!this.zzoe.contains(Integer.valueOf(i18))) {
                if (i17 == i16) {
                    return i18;
                }
                i17++;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.common.data.ExclusionFilterable
    public final void filterOut(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList<Integer> arrayList = this.zzof.hasObservers() ? new ArrayList<>() : null;
        ArrayList<Integer> arrayListZza = zza(str, arrayList);
        if (!this.zzof.hasObservers()) {
            this.zzoe.addAll(arrayListZza);
            return;
        }
        int i16 = 0;
        int i17 = 0;
        for (int size = arrayListZza.size() - 1; size >= 0; size--) {
            int iIntValue = arrayList.get(size).intValue();
            if (!(iIntValue < 0)) {
                this.zzoe.add(Integer.valueOf(arrayListZza.get(size).intValue()));
                if (i16 == 0) {
                    i16 = 1;
                    i17 = iIntValue;
                } else if (iIntValue == i17 - 1) {
                    i17--;
                    i16++;
                } else {
                    this.zzof.onDataRangeRemoved(i17, i16);
                    i16 = 1;
                    i17 = iIntValue;
                }
            }
        }
        if (i16 > 0) {
            this.zzof.onDataRangeRemoved(i17, i16);
        }
    }

    @Override // com.google.android.gms.common.data.DataBuffer
    public final int getCount() {
        return this.mDataBuffer.getCount() - this.zzoe.size();
    }

    @Override // com.google.android.gms.common.data.FilteredDataBuffer, com.google.android.gms.common.data.DataBuffer, com.google.android.gms.common.api.Releasable
    public final void release() {
        super.release();
        this.zzof.clear();
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver.Observable
    public final void removeObserver(DataBufferObserver dataBufferObserver) {
        this.zzof.removeObserver(dataBufferObserver);
    }

    @Override // com.google.android.gms.common.data.ExclusionFilterable
    public final void unfilter(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList<Integer> arrayList = this.zzof.hasObservers() ? new ArrayList<>() : null;
        ArrayList<Integer> arrayListZza = zza(str, arrayList);
        if (!this.zzof.hasObservers()) {
            this.zzoe.removeAll(arrayListZza);
            return;
        }
        int i16 = 0;
        int i17 = 0;
        for (int size = arrayListZza.size() - 1; size >= 0; size--) {
            int iIntValue = arrayList.get(size).intValue();
            if (iIntValue < 0) {
                this.zzoe.remove(Integer.valueOf(arrayListZza.get(size).intValue()));
                int i18 = (-iIntValue) - 1;
                if (i16 == 0) {
                    i16 = 1;
                    i17 = i18;
                } else if (i18 == i17) {
                    i16++;
                } else {
                    this.zzof.onDataRangeInserted(i17, i16);
                    i16 = 1;
                    i17 = i18;
                }
            }
        }
        if (i16 > 0) {
            this.zzof.onDataRangeInserted(i17, i16);
        }
    }
}
