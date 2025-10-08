package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.data.DataBufferRef;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class zzdf extends DataBufferRef implements DataItem {
    private final int zzdl;

    public zzdf(DataHolder dataHolder, int i16, int i17) {
        super(dataHolder, i16);
        this.zzdl = i17;
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final /* synthetic */ DataItem freeze() {
        return new zzdc(this);
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final Map<String, DataItemAsset> getAssets() {
        HashMap map = new HashMap(this.zzdl);
        for (int i16 = 0; i16 < this.zzdl; i16++) {
            zzdb zzdbVar = new zzdb(this.mDataHolder, this.mDataRow + i16);
            if (zzdbVar.getDataItemKey() != null) {
                map.put(zzdbVar.getDataItemKey(), zzdbVar);
            }
        }
        return map;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final byte[] getData() {
        return getByteArray("data");
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final Uri getUri() {
        return Uri.parse(getString(ConstantsKinda.INTENT_LITEAPP_PATH));
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final DataItem setData(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        boolean zIsLoggable = Log.isLoggable("DataItem", 3);
        byte[] data = getData();
        Map<String, DataItemAsset> assets = getAssets();
        StringBuilder sb6 = new StringBuilder("DataItemRef{ ");
        String strValueOf = String.valueOf(getUri());
        StringBuilder sb7 = new StringBuilder(strValueOf.length() + 4);
        sb7.append("uri=");
        sb7.append(strValueOf);
        sb6.append(sb7.toString());
        String strValueOf2 = String.valueOf(data == null ? "null" : Integer.valueOf(data.length));
        StringBuilder sb8 = new StringBuilder(strValueOf2.length() + 9);
        sb8.append(", dataSz=");
        sb8.append(strValueOf2);
        sb6.append(sb8.toString());
        int size = assets.size();
        StringBuilder sb9 = new StringBuilder(23);
        sb9.append(", numAssets=");
        sb9.append(size);
        sb6.append(sb9.toString());
        if (zIsLoggable && !assets.isEmpty()) {
            sb6.append(", assets=[");
            String str = "";
            for (Map.Entry<String, DataItemAsset> entry : assets.entrySet()) {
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
