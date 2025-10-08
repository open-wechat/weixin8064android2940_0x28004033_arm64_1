package b0;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class b extends Binder implements c {

    /* renamed from: d */
    public static final /* synthetic */ int f10508d = 0;

    public b() {
        attachInterface(this, c.f10509e0);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        String str = c.f10509e0;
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
        ((e) this).q5(parcel.readInt(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }
}
