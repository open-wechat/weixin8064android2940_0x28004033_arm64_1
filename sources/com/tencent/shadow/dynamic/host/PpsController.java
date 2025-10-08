package com.tencent.shadow.dynamic.host;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import com.tencent.shadow.core.common.InstalledApk;
import java.util.Map;

/* loaded from: classes11.dex */
public class PpsController {
    public static final int VERSION = 1;
    private final IBinder mRemote;

    public PpsController(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    public IBinder asBinder() {
        return this.mRemote;
    }

    public PpsStatus checkPpsId(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return new PpsStatus(parcelObtain2);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public void exit() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public IBinder getPluginLoader() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readStrongBinder();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public PpsStatus getPpsStatus() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return new PpsStatus(parcelObtain2);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public void initCrashHandlerByFd(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            if (parcelFileDescriptor != null) {
                parcelObtain.writeInt(1);
                parcelFileDescriptor.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (parcelFileDescriptor2 != null) {
                parcelObtain.writeInt(1);
                parcelFileDescriptor2.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public Boolean isBinderAlive() {
        return Boolean.valueOf(this.mRemote.isBinderAlive());
    }

    public void loadPluginLoader(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
            int i16 = parcelObtain2.readInt();
            if (i16 == 1) {
                throw FailedException.CREATOR.createFromParcel(parcelObtain2);
            }
            if (i16 == 0) {
                return;
            }
            throw new RuntimeException("\u4e0d\u8ba4\u8bc6\u7684Code==" + i16);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public void loadPluginLoaderByApk(String str, InstalledApk installedApk, ParcelFileDescriptor parcelFileDescriptor) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(installedApk != null ? 1 : 0);
            if (installedApk != null) {
                installedApk.writeToParcel(parcelObtain, 0);
            }
            parcelObtain.writeInt(parcelFileDescriptor != null ? 1 : 0);
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.writeToParcel(parcelObtain, 0);
            }
            this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
            int i16 = parcelObtain2.readInt();
            if (i16 == 1) {
                throw FailedException.CREATOR.createFromParcel(parcelObtain2);
            }
            if (i16 == 0) {
                return;
            }
            throw new RuntimeException("\u4e0d\u8ba4\u8bc6\u7684Code==" + i16);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public void loadRuntime(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
            int i16 = parcelObtain2.readInt();
            if (i16 == 1) {
                throw FailedException.CREATOR.createFromParcel(parcelObtain2);
            }
            if (i16 == 0) {
                return;
            }
            throw new RuntimeException("\u4e0d\u8ba4\u8bc6\u7684Code==" + i16);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public void setHostOpenedFds(Map<String, ParcelFileDescriptor> map) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            parcelObtain.writeInt(map.size());
            for (Map.Entry<String, ParcelFileDescriptor> entry : map.entrySet()) {
                parcelObtain.writeString(entry.getKey());
                entry.getValue().writeToParcel(parcelObtain, 0);
            }
            this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public void setSystemService(IBinder iBinder) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            parcelObtain.writeStrongBinder(iBinder);
            this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public void setUuidManager(IBinder iBinder) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(PpsBinder.DESCRIPTOR);
            parcelObtain.writeStrongBinder(iBinder);
            this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
