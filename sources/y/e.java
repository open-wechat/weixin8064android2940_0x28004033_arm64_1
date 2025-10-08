package y;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class e extends Binder implements IInterface {
    public e() {
        attachInterface(this, "android.support.customtabs.IPostMessageService");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        Bundle bundle;
        Parcel parcelObtain;
        Parcel parcelObtain2;
        if (i16 == 2) {
            parcel.enforceInterface("android.support.customtabs.IPostMessageService");
            c cVarC = b.c(parcel.readStrongBinder());
            bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
            a aVar = (a) cVarC;
            aVar.getClass();
            parcelObtain = Parcel.obtain();
            parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsCallback");
                if (bundle != null) {
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                } else {
                    parcelObtain.writeInt(0);
                }
                aVar.f428545d.transact(4, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                parcelObtain2.recycle();
                parcelObtain.recycle();
                parcel2.writeNoException();
                return true;
            } finally {
            }
        }
        if (i16 != 3) {
            if (i16 != 1598968902) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            parcel2.writeString("android.support.customtabs.IPostMessageService");
            return true;
        }
        parcel.enforceInterface("android.support.customtabs.IPostMessageService");
        c cVarC2 = b.c(parcel.readStrongBinder());
        String string = parcel.readString();
        bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
        a aVar2 = (a) cVarC2;
        aVar2.getClass();
        parcelObtain = Parcel.obtain();
        parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsCallback");
            parcelObtain.writeString(string);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            aVar2.f428545d.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            parcel2.writeNoException();
            return true;
        } finally {
        }
    }
}
