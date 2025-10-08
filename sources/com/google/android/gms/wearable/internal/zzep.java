package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.PutDataRequest;

/* loaded from: classes11.dex */
public interface zzep extends IInterface {
    void zza(zzek zzekVar);

    void zza(zzek zzekVar, int i16);

    void zza(zzek zzekVar, Uri uri);

    void zza(zzek zzekVar, Uri uri, int i16);

    void zza(zzek zzekVar, Asset asset);

    void zza(zzek zzekVar, PutDataRequest putDataRequest);

    void zza(zzek zzekVar, zzd zzdVar);

    void zza(zzek zzekVar, zzei zzeiVar, String str);

    void zza(zzek zzekVar, zzfw zzfwVar);

    void zza(zzek zzekVar, String str);

    void zza(zzek zzekVar, String str, int i16);

    void zza(zzek zzekVar, String str, ParcelFileDescriptor parcelFileDescriptor);

    void zza(zzek zzekVar, String str, ParcelFileDescriptor parcelFileDescriptor, long j16, long j17);

    void zza(zzek zzekVar, String str, String str2);

    void zza(zzek zzekVar, String str, String str2, byte[] bArr);

    void zzb(zzek zzekVar);

    void zzb(zzek zzekVar, Uri uri, int i16);

    void zzb(zzek zzekVar, zzei zzeiVar, String str);

    void zzb(zzek zzekVar, String str);

    void zzb(zzek zzekVar, String str, int i16);

    void zzc(zzek zzekVar);

    void zzc(zzek zzekVar, String str);
}
