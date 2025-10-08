package com.tencent.matrix.lifecycle.supervisor;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class i extends Binder implements j {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f34255d = 0;

    public i() {
        attachInterface(this, "com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
            return true;
        }
        g eVar = null;
        switch (i16) {
            case 1:
                parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                ProcessToken[] processTokenArr = (ProcessToken[]) parcel.createTypedArray(ProcessToken.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
                    eVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof g)) ? new e(strongBinder) : (g) iInterfaceQueryLocalInterface;
                }
                ((z0) this).v6(processTokenArr, eVar);
                parcel2.writeNoException();
                return true;
            case 2:
                parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                ((z0) this).Je(parcel.readInt() != 0 ? ProcessToken.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 3:
                parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                ((z0) this).G2(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 4:
                parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                ((z0) this).Jd(parcel.readInt() != 0 ? ProcessToken.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 5:
                parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                ((z0) this).C3(parcel.readInt() != 0 ? ProcessToken.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 6:
                parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                ((z0) this).C9(parcel.readInt() != 0 ? ProcessToken.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 7:
                parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                String strA3 = ((z0) this).a3();
                parcel2.writeNoException();
                parcel2.writeString(strA3);
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
