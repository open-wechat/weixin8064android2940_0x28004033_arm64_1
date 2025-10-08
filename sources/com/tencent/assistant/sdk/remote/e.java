package com.tencent.assistant.sdk.remote;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class e extends Binder implements f {
    private static final String DESCRIPTOR = "com.tencent.assistant.sdk.SDKActionCallback";
    static final int TRANSACTION_onActionResult = 1;

    public e() {
        attachInterface(this, DESCRIPTOR);
    }

    public static f asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof f)) ? new d(iBinder) : (f) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 == 1) {
            parcel.enforceInterface(DESCRIPTOR);
            onActionResult(parcel.createByteArray());
            return true;
        }
        if (i16 != 1598968902) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        parcel2.writeString(DESCRIPTOR);
        return true;
    }
}
