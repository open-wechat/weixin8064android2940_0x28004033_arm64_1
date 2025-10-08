package com.google.android.gms.wearable.internal;

import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;

/* loaded from: classes11.dex */
public final class zzcx implements DataEvent {
    private int type;
    private DataItem zzdg;

    public zzcx(DataEvent dataEvent) {
        this.type = dataEvent.getType();
        this.zzdg = dataEvent.getDataItem().freeze();
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final /* bridge */ /* synthetic */ DataEvent freeze() {
        return this;
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final DataItem getDataItem() {
        return this.zzdg;
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public final int getType() {
        return this.type;
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final boolean isDataValid() {
        return true;
    }

    public final String toString() {
        String str = getType() == 1 ? "changed" : getType() == 2 ? "deleted" : Platform.UNKNOWN;
        String strValueOf = String.valueOf(getDataItem());
        StringBuilder sb6 = new StringBuilder(str.length() + 35 + strValueOf.length());
        sb6.append("DataEventEntity{ type=");
        sb6.append(str);
        sb6.append(", dataitem=");
        sb6.append(strValueOf);
        sb6.append(" }");
        return sb6.toString();
    }
}
