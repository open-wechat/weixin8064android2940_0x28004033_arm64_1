package com.google.android.gms.wearable;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.internal.Asserts;

/* loaded from: classes11.dex */
public class PutDataMapRequest {
    private final DataMap zzr;
    private final PutDataRequest zzs;

    private PutDataMapRequest(PutDataRequest putDataRequest, DataMap dataMap) {
        this.zzs = putDataRequest;
        DataMap dataMap2 = new DataMap();
        this.zzr = dataMap2;
        if (dataMap != null) {
            dataMap2.putAll(dataMap);
        }
    }

    public static PutDataMapRequest create(String str) {
        Asserts.checkNotNull(str, "path must not be null");
        return new PutDataMapRequest(PutDataRequest.create(str), null);
    }

    public static PutDataMapRequest createFromDataMapItem(DataMapItem dataMapItem) {
        Asserts.checkNotNull(dataMapItem, "source must not be null");
        return new PutDataMapRequest(PutDataRequest.zza(dataMapItem.getUri()), dataMapItem.getDataMap());
    }

    public static PutDataMapRequest createWithAutoAppendedId(String str) {
        Asserts.checkNotNull(str, "pathPrefix must not be null");
        return new PutDataMapRequest(PutDataRequest.createWithAutoAppendedId(str), null);
    }

    public PutDataRequest asPutDataRequest() {
        com.google.android.gms.internal.wearable.zzf zzfVarZza = com.google.android.gms.internal.wearable.zze.zza(this.zzr);
        this.zzs.setData(com.google.android.gms.internal.wearable.zzt.zzb(zzfVarZza.zzfw));
        int size = zzfVarZza.zzfx.size();
        for (int i16 = 0; i16 < size; i16++) {
            String string = Integer.toString(i16);
            Asset asset = zzfVarZza.zzfx.get(i16);
            if (string == null) {
                String strValueOf = String.valueOf(asset);
                StringBuilder sb6 = new StringBuilder(strValueOf.length() + 26);
                sb6.append("asset key cannot be null: ");
                sb6.append(strValueOf);
                throw new IllegalStateException(sb6.toString());
            }
            if (asset == null) {
                throw new IllegalStateException(string.length() != 0 ? "asset cannot be null: key=".concat(string) : new String("asset cannot be null: key="));
            }
            if (Log.isLoggable(DataMap.TAG, 3)) {
                new StringBuilder(string.length() + 33 + String.valueOf(asset).length());
            }
            this.zzs.putAsset(string, asset);
        }
        return this.zzs;
    }

    public DataMap getDataMap() {
        return this.zzr;
    }

    public Uri getUri() {
        return this.zzs.getUri();
    }

    public boolean isUrgent() {
        return this.zzs.isUrgent();
    }

    public PutDataMapRequest setUrgent() {
        this.zzs.setUrgent();
        return this;
    }
}
