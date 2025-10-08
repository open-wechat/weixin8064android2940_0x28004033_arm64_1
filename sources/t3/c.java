package t3;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import u3.p;
import u3.q;

/* loaded from: classes14.dex */
public abstract class c extends Binder implements d {
    public c() {
        attachInterface(this, d.W0);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        b aVar;
        String str = d.W0;
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i16 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i16 != 1) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(b.V0);
            aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new a(strongBinder) : (b) iInterfaceQueryLocalInterface;
        }
        q qVar = (q) this;
        if (aVar != null) {
            qVar.f369219d.a(new p(aVar));
        }
        return true;
    }
}
