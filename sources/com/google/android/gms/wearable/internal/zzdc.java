package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class zzdc implements DataItem {
    private byte[] data;
    private Uri uri;
    private Map<String, DataItemAsset> zzdo;

    public zzdc(DataItem dataItem) {
        this.uri = dataItem.getUri();
        this.data = dataItem.getData();
        HashMap map = new HashMap();
        for (Map.Entry<String, DataItemAsset> entry : dataItem.getAssets().entrySet()) {
            if (entry.getKey() != null) {
                map.put(entry.getKey(), entry.getValue().freeze());
            }
        }
        this.zzdo = Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final /* bridge */ /* synthetic */ DataItem freeze() {
        return this;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final Map<String, DataItemAsset> getAssets() {
        return this.zzdo;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final byte[] getData() {
        return this.data;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final Uri getUri() {
        return this.uri;
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final boolean isDataValid() {
        return true;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final DataItem setData(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        boolean zIsLoggable = Log.isLoggable("DataItem", 3);
        StringBuilder sb6 = new StringBuilder("DataItemEntity{ ");
        String strValueOf = String.valueOf(this.uri);
        StringBuilder sb7 = new StringBuilder(strValueOf.length() + 4);
        sb7.append("uri=");
        sb7.append(strValueOf);
        sb6.append(sb7.toString());
        byte[] bArr = this.data;
        String strValueOf2 = String.valueOf(bArr == null ? "null" : Integer.valueOf(bArr.length));
        StringBuilder sb8 = new StringBuilder(strValueOf2.length() + 9);
        sb8.append(", dataSz=");
        sb8.append(strValueOf2);
        sb6.append(sb8.toString());
        int size = this.zzdo.size();
        StringBuilder sb9 = new StringBuilder(23);
        sb9.append(", numAssets=");
        sb9.append(size);
        sb6.append(sb9.toString());
        if (zIsLoggable && !this.zzdo.isEmpty()) {
            sb6.append(", assets=[");
            String str = "";
            for (Map.Entry<String, DataItemAsset> entry : this.zzdo.entrySet()) {
                String key = entry.getKey();
                String id6 = entry.getValue().getId();
                StringBuilder sb10 = new StringBuilder(str.length() + 2 + String.valueOf(key).length() + String.valueOf(id6).length());
                sb10.append(str);
                sb10.append(key);
                sb10.append(": ");
                sb10.append(id6);
                sb6.append(sb10.toString());
                str = ", ";
            }
            sb6.append("]");
        }
        sb6.append(" }");
        return sb6.toString();
    }
}
