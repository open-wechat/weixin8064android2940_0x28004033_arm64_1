package com.google.android.gms.wearable.internal;

import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.common.data.DataBufferRef;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;

/* loaded from: classes11.dex */
public final class zzcy extends DataBufferRef implements DataEvent {
    private final int zzdl;

    public zzcy(DataHolder dataHolder, int i16, int i17) {
        super(dataHolder, i16);
        this.zzdl = i17;
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final /* synthetic */ DataEvent freeze() {
        return new zzcx(this);
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final DataItem getDataItem() {
        return new zzdf(this.mDataHolder, this.mDataRow, this.zzdl);
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final int getType() {
        return getInteger("event_type");
    }

    public final String toString() {
        String str = getType() == 1 ? "changed" : getType() == 2 ? "deleted" : Platform.UNKNOWN;
        String strValueOf = String.valueOf(getDataItem());
        StringBuilder sb6 = new StringBuilder(str.length() + 32 + strValueOf.length());
        sb6.append("DataEventRef{ type=");
        sb6.append(str);
        sb6.append(", dataitem=");
        sb6.append(strValueOf);
        sb6.append(" }");
        return sb6.toString();
    }
}
