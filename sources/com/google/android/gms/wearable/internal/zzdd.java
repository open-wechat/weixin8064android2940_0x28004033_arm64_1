package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class zzdd extends AbstractSafeParcelable implements DataItem {
    public static final Parcelable.Creator<zzdd> CREATOR = new zzde();
    private byte[] data;
    private final Uri uri;
    private final Map<String, DataItemAsset> zzdo;

    public zzdd(Uri uri, Bundle bundle, byte[] bArr) {
        this.uri = uri;
        HashMap map = new HashMap();
        bundle.setClassLoader(DataItemAssetParcelable.class.getClassLoader());
        for (String str : bundle.keySet()) {
            map.put(str, (DataItemAssetParcelable) bundle.getParcelable(str));
        }
        this.zzdo = map;
        this.data = bArr;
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
    public final /* synthetic */ DataItem setData(byte[] bArr) {
        this.data = bArr;
        return this;
    }

    public final String toString() {
        String str;
        boolean zIsLoggable = Log.isLoggable("DataItem", 3);
        StringBuilder sb6 = new StringBuilder("DataItemParcelable[@");
        sb6.append(Integer.toHexString(hashCode()));
        byte[] bArr = this.data;
        String strValueOf = String.valueOf(bArr == null ? "null" : Integer.valueOf(bArr.length));
        StringBuilder sb7 = new StringBuilder(strValueOf.length() + 8);
        sb7.append(",dataSz=");
        sb7.append(strValueOf);
        sb6.append(sb7.toString());
        int size = this.zzdo.size();
        StringBuilder sb8 = new StringBuilder(23);
        sb8.append(", numAssets=");
        sb8.append(size);
        sb6.append(sb8.toString());
        String strValueOf2 = String.valueOf(this.uri);
        StringBuilder sb9 = new StringBuilder(strValueOf2.length() + 6);
        sb9.append(", uri=");
        sb9.append(strValueOf2);
        sb6.append(sb9.toString());
        if (zIsLoggable) {
            sb6.append("]\n  assets: ");
            for (String str2 : this.zzdo.keySet()) {
                String strValueOf3 = String.valueOf(this.zzdo.get(str2));
                StringBuilder sb10 = new StringBuilder(String.valueOf(str2).length() + 7 + strValueOf3.length());
                sb10.append("\n    ");
                sb10.append(str2);
                sb10.append(": ");
                sb10.append(strValueOf3);
                sb6.append(sb10.toString());
            }
            str = "\n  ]";
        } else {
            str = "]";
        }
        sb6.append(str);
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, getUri(), i16, false);
        Bundle bundle = new Bundle();
        bundle.setClassLoader(DataItemAssetParcelable.class.getClassLoader());
        for (Map.Entry<String, DataItemAsset> entry : this.zzdo.entrySet()) {
            bundle.putParcelable(entry.getKey(), new DataItemAssetParcelable(entry.getValue()));
        }
        SafeParcelWriter.writeBundle(parcel, 4, bundle, false);
        SafeParcelWriter.writeByteArray(parcel, 5, getData(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
