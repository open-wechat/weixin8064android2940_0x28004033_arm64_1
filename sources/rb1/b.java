package rb1;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import l91.f;

/* loaded from: classes8.dex */
public abstract class b extends Binder implements c {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f343927d = 0;

    public b() {
        attachInterface(this, "com.tencent.mm.plugin.appbrand.preloading.IAppBrandProgressTriggerCall");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        e dVar;
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.appbrand.preloading.IAppBrandProgressTriggerCall");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.appbrand.preloading.IAppBrandProgressTriggerCall");
            return true;
        }
        if (i16 == 1) {
            int iX3 = ((f) this).x3(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeInt(iX3);
        } else {
            if (i16 != 2) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                dVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.appbrand.preloading.IAppBrandProgressTriggerCallback");
                dVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof e)) ? new d(strongBinder) : (e) iInterfaceQueryLocalInterface;
            }
            f fVar = (f) this;
            fVar.f296796e.setCallback(dVar);
            if (dVar != null) {
                d dVar2 = (d) dVar;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.appbrand.preloading.IAppBrandProgressTriggerCallback");
                    parcelObtain.writeStrongBinder(fVar);
                    dVar2.f343928d.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
            parcel2.writeNoException();
        }
        return true;
    }
}
