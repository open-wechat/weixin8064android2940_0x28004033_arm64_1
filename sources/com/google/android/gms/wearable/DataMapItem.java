package com.google.android.gms.wearable;

import android.net.Uri;
import android.util.Base64;
import com.google.android.gms.common.internal.Asserts;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class DataMapItem {
    private final Uri uri;
    private final DataMap zzr;

    private DataMapItem(DataItem dataItem) {
        this.uri = dataItem.getUri();
        this.zzr = zza(dataItem.freeze());
    }

    public static DataMapItem fromDataItem(DataItem dataItem) {
        Asserts.checkNotNull(dataItem, "dataItem must not be null");
        return new DataMapItem(dataItem);
    }

    private static DataMap zza(DataItem dataItem) {
        if (dataItem.getData() == null && dataItem.getAssets().size() > 0) {
            throw new IllegalArgumentException("Cannot create DataMapItem from a DataItem  that wasn't made with DataMapItem.");
        }
        if (dataItem.getData() == null) {
            return new DataMap();
        }
        try {
            ArrayList arrayList = new ArrayList();
            int size = dataItem.getAssets().size();
            for (int i16 = 0; i16 < size; i16++) {
                DataItemAsset dataItemAsset = dataItem.getAssets().get(Integer.toString(i16));
                if (dataItemAsset == null) {
                    String strValueOf = String.valueOf(dataItem);
                    StringBuilder sb6 = new StringBuilder(strValueOf.length() + 64);
                    sb6.append("Cannot find DataItemAsset referenced in data at ");
                    sb6.append(i16);
                    sb6.append(" for ");
                    sb6.append(strValueOf);
                    throw new IllegalStateException(sb6.toString());
                }
                arrayList.add(Asset.createFromRef(dataItemAsset.getId()));
            }
            return com.google.android.gms.internal.wearable.zze.zza(new com.google.android.gms.internal.wearable.zzf(com.google.android.gms.internal.wearable.zzg.zza(dataItem.getData()), arrayList));
        } catch (com.google.android.gms.internal.wearable.zzs | NullPointerException e16) {
            new StringBuilder(String.valueOf(dataItem.getUri()).length() + 50 + String.valueOf(Base64.encodeToString(dataItem.getData(), 0)).length());
            String strValueOf2 = String.valueOf(dataItem.getUri());
            StringBuilder sb7 = new StringBuilder(strValueOf2.length() + 44);
            sb7.append("Unable to parse datamap from dataItem.  uri=");
            sb7.append(strValueOf2);
            throw new IllegalStateException(sb7.toString(), e16);
        }
    }

    public DataMap getDataMap() {
        return this.zzr;
    }

    public Uri getUri() {
        return this.uri;
    }
}
