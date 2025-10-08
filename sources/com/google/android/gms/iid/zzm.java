package com.google.android.gms.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Parcel;

/* loaded from: classes11.dex */
public final class zzm extends com.google.android.gms.internal.gcm.zzd implements zzl {
    public zzm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.iid.IMessengerCompat");
    }

    @Override // com.google.android.gms.iid.zzl
    public final void send(Message message) {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        com.google.android.gms.internal.gcm.zze.zzd(parcelObtainAndWriteInterfaceToken, message);
        transactOneway(1, parcelObtainAndWriteInterfaceToken);
    }
}
