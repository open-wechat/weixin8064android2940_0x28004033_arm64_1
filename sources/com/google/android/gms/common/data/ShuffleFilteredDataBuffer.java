package com.google.android.gms.common.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class ShuffleFilteredDataBuffer<T> extends FilteredDataBuffer<T> {
    private final List<Integer> zzoh;
    private final int zzoi;

    public ShuffleFilteredDataBuffer(DataBuffer<T> dataBuffer, int i16) {
        super(dataBuffer);
        this.zzoi = i16;
        int count = this.mDataBuffer.getCount();
        if (i16 > count) {
            throw new IllegalArgumentException("numIndexes must be smaller or equal to max");
        }
        ArrayList arrayList = new ArrayList(count);
        for (int i17 = 0; i17 < count; i17++) {
            arrayList.add(Integer.valueOf(i17));
        }
        Collections.shuffle(arrayList);
        this.zzoh = arrayList.subList(0, i16);
    }

    @Override // com.google.android.gms.common.data.FilteredDataBuffer
    public final int computeRealPosition(int i16) {
        if (i16 >= 0 && i16 < getCount()) {
            return this.zzoh.get(i16).intValue();
        }
        StringBuilder sb6 = new StringBuilder(53);
        sb6.append("Position ");
        sb6.append(i16);
        sb6.append(" is out of bounds for this buffer");
        throw new IllegalArgumentException(sb6.toString());
    }

    @Override // com.google.android.gms.common.data.DataBuffer
    public final int getCount() {
        return Math.min(this.zzoi, this.mDataBuffer.getCount());
    }
}
