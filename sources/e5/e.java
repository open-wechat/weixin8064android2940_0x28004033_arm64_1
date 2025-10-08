package e5;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes10.dex */
public abstract class e extends Binder implements IInterface {
    public e() {
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        d cVar = null;
        if (i16 == 1) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                cVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d)) ? new c(strongBinder) : (d) iInterfaceQueryLocalInterface;
            }
            int iD = ((l) this).d(cVar, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(iD);
            return true;
        }
        if (i16 != 2) {
            if (i16 == 3) {
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                ((l) this).c(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            if (i16 != 1598968902) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }
        parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            cVar = (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof d)) ? new c(strongBinder2) : (d) iInterfaceQueryLocalInterface2;
        }
        int i18 = parcel.readInt();
        l lVar = (l) this;
        synchronized (lVar.f218596d.f8002f) {
            lVar.f218596d.f8002f.unregister(cVar);
            lVar.f218596d.f8001e.remove(Integer.valueOf(i18));
        }
        parcel2.writeNoException();
        return true;
    }
}
