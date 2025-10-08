package com.tencent.shadow.dynamic.host;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public interface ISystemServiceManager extends IInterface {
    public static final String DESCRIPTOR = "com.tencent.shadow.dynamic.host.ISystemServiceManager";
    public static final int TRANSACTION_CODE_FAILED_EXCEPTION = 1;
    public static final int TRANSACTION_CODE_NOT_FOUND_EXCEPTION = 2;
    public static final int TRANSACTION_CODE_NO_EXCEPTION = 0;
    public static final int TRANSACTION_addService = 2;
    public static final int TRANSACTION_getService = 1;

    public static class Proxy implements ISystemServiceManager {
        private IBinder mRemote;

        public Proxy(IBinder iBinder) {
            this.mRemote = iBinder;
        }

        @Override // com.tencent.shadow.dynamic.host.ISystemServiceManager
        public boolean addService(String str, IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(ISystemServiceManager.DESCRIPTOR);
                parcelObtain.writeString(str);
                parcelObtain.writeStrongBinder(iBinder);
                this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() == 1;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mRemote;
        }

        @Override // com.tencent.shadow.dynamic.host.ISystemServiceManager
        public IBinder getService(String str) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(ISystemServiceManager.DESCRIPTOR);
                parcelObtain.writeString(str);
                this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readStrongBinder();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public static abstract class Stub extends Binder implements ISystemServiceManager {
        public Stub() {
            attachInterface(this, ISystemServiceManager.DESCRIPTOR);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
            String str = ISystemServiceManager.DESCRIPTOR;
            if (i16 == 1) {
                parcel.enforceInterface(str);
                IBinder service = getService(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongBinder(service);
                return true;
            }
            if (i16 != 2) {
                if (i16 != 1598968902) {
                    return super.onTransact(i16, parcel, parcel2, i17);
                }
                parcel2.writeString(str);
                return true;
            }
            parcel.enforceInterface(str);
            boolean zAddService = addService(parcel.readString(), parcel.readStrongBinder());
            parcel2.writeNoException();
            parcel2.writeInt(zAddService ? 1 : 0);
            return true;
        }
    }

    boolean addService(String str, IBinder iBinder);

    IBinder getService(String str);
}
