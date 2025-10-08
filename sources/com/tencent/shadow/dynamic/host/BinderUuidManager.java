package com.tencent.shadow.dynamic.host;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import com.tencent.shadow.core.common.InstalledApk;

/* loaded from: classes11.dex */
class BinderUuidManager implements UuidManager {
    private IBinder mRemote;

    public BinderUuidManager(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    private void checkException(Parcel parcel) throws FailedException, NotFoundException {
        int i16 = parcel.readInt();
        if (i16 == 1) {
            throw FailedException.CREATOR.createFromParcel(parcel);
        }
        if (i16 == 2) {
            throw new NotFoundException(parcel);
        }
        if (i16 == 0) {
            return;
        }
        throw new RuntimeException("\u4e0d\u8ba4\u8bc6\u7684Code==" + i16);
    }

    @Override // com.tencent.shadow.dynamic.host.UuidManager
    public ParcelFileDescriptor getAndroidJar() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(UuidManager.DESCRIPTOR);
            this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
            checkException(parcelObtain2);
            return parcelObtain2.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.shadow.dynamic.host.UuidManager
    public InstalledApk getPlugin(String str, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(UuidManager.DESCRIPTOR);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
            checkException(parcelObtain2);
            return parcelObtain2.readInt() != 0 ? InstalledApk.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.shadow.dynamic.host.UuidManager
    public InstalledApk getPluginLoader(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(UuidManager.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
            checkException(parcelObtain2);
            return parcelObtain2.readInt() != 0 ? InstalledApk.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.shadow.dynamic.host.UuidManager
    public InstalledApk getRuntime(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(UuidManager.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
            checkException(parcelObtain2);
            return parcelObtain2.readInt() != 0 ? InstalledApk.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
