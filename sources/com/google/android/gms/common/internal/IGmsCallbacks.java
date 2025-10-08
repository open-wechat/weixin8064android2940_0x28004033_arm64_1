package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public interface IGmsCallbacks extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.stable.zzb implements IGmsCallbacks {

        public static class Proxy extends com.google.android.gms.internal.stable.zza implements IGmsCallbacks {
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IGmsCallbacks");
            }

            @Override // com.google.android.gms.common.internal.IGmsCallbacks
            public void onAccountValidationComplete(int i16, Bundle bundle) {
                Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                parcelObtainAndWriteInterfaceToken.writeInt(i16);
                com.google.android.gms.internal.stable.zzc.zza(parcelObtainAndWriteInterfaceToken, bundle);
                transactAndReadExceptionReturnVoid(2, parcelObtainAndWriteInterfaceToken);
            }

            @Override // com.google.android.gms.common.internal.IGmsCallbacks
            public void onPostInitComplete(int i16, IBinder iBinder, Bundle bundle) {
                Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                parcelObtainAndWriteInterfaceToken.writeInt(i16);
                parcelObtainAndWriteInterfaceToken.writeStrongBinder(iBinder);
                com.google.android.gms.internal.stable.zzc.zza(parcelObtainAndWriteInterfaceToken, bundle);
                transactAndReadExceptionReturnVoid(1, parcelObtainAndWriteInterfaceToken);
            }

            @Override // com.google.android.gms.common.internal.IGmsCallbacks
            public void onPostInitCompleteWithConnectionInfo(int i16, IBinder iBinder, ConnectionInfo connectionInfo) {
                Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                parcelObtainAndWriteInterfaceToken.writeInt(i16);
                parcelObtainAndWriteInterfaceToken.writeStrongBinder(iBinder);
                com.google.android.gms.internal.stable.zzc.zza(parcelObtainAndWriteInterfaceToken, connectionInfo);
                transactAndReadExceptionReturnVoid(3, parcelObtainAndWriteInterfaceToken);
            }
        }

        public Stub() {
            super("com.google.android.gms.common.internal.IGmsCallbacks");
        }

        public static IGmsCallbacks asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsCallbacks");
            return iInterfaceQueryLocalInterface instanceof IGmsCallbacks ? (IGmsCallbacks) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.gms.internal.stable.zzb
        public boolean dispatchTransaction(int i16, Parcel parcel, Parcel parcel2, int i17) {
            if (i16 == 1) {
                onPostInitComplete(parcel.readInt(), parcel.readStrongBinder(), (Bundle) com.google.android.gms.internal.stable.zzc.zza(parcel, Bundle.CREATOR));
            } else if (i16 == 2) {
                onAccountValidationComplete(parcel.readInt(), (Bundle) com.google.android.gms.internal.stable.zzc.zza(parcel, Bundle.CREATOR));
            } else {
                if (i16 != 3) {
                    return false;
                }
                onPostInitCompleteWithConnectionInfo(parcel.readInt(), parcel.readStrongBinder(), (ConnectionInfo) com.google.android.gms.internal.stable.zzc.zza(parcel, ConnectionInfo.CREATOR));
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onAccountValidationComplete(int i16, Bundle bundle);

    void onPostInitComplete(int i16, IBinder iBinder, Bundle bundle);

    void onPostInitCompleteWithConnectionInfo(int i16, IBinder iBinder, ConnectionInfo connectionInfo);
}
