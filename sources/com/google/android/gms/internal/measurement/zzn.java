package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class zzn implements IInterface {
    private final IBinder zzqi;
    private final String zzqj;

    public zzn(IBinder iBinder, String str) {
        this.zzqi = iBinder;
        this.zzqj = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.zzqi;
    }

    public final Parcel obtainAndWriteInterfaceToken() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.zzqj);
        return parcelObtain;
    }

    public final Parcel transactAndReadException(int i16, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.zzqi.transact(i16, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e16) {
                parcelObtain.recycle();
                throw e16;
            }
        } finally {
            parcel.recycle();
        }
    }

    public final void transactAndReadExceptionReturnVoid(int i16, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.zzqi.transact(i16, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    public final void transactOneway(int i16, Parcel parcel) {
        try {
            this.zzqi.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
