package y;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import t0.n;

/* loaded from: classes11.dex */
public abstract class d extends Binder implements IInterface {
    public d() {
        attachInterface(this, "android.support.customtabs.ICustomTabsService");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 == 1598968902) {
            parcel2.writeString("android.support.customtabs.ICustomTabsService");
            return true;
        }
        int iC = 0;
        switch (i16) {
            case 2:
                parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                boolean zH = ((p0.b) this).f323553d.h(parcel.readLong());
                parcel2.writeNoException();
                parcel2.writeInt(zH ? 1 : 0);
                return true;
            case 3:
                parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                c cVarC = b.c(parcel.readStrongBinder());
                p0.b bVar = (p0.b) this;
                p0.c cVar = new p0.c(cVarC);
                try {
                    p0.a aVar = new p0.a(bVar, cVar);
                    synchronized (bVar.f323553d.f5624d) {
                        cVarC.asBinder().linkToDeath(aVar, 0);
                        ((n) bVar.f323553d.f5624d).put(cVarC.asBinder(), aVar);
                    }
                    iC = bVar.f323553d.c(cVar);
                } catch (RemoteException unused) {
                }
                parcel2.writeNoException();
                parcel2.writeInt(iC);
                return true;
            case 4:
                parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                boolean zB = ((p0.b) this).f323553d.b(new p0.c(b.c(parcel.readStrongBinder())), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.createTypedArrayList(Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zB ? 1 : 0);
                return true;
            case 5:
                parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                Bundle bundleA = ((p0.b) this).f323553d.a(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (bundleA != null) {
                    parcel2.writeInt(1);
                    bundleA.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 6:
                parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                boolean zF = ((p0.b) this).f323553d.f(new p0.c(b.c(parcel.readStrongBinder())), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zF ? 1 : 0);
                return true;
            case 7:
                parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                boolean zE = ((p0.b) this).f323553d.e(new p0.c(b.c(parcel.readStrongBinder())), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zE ? 1 : 0);
                return true;
            case 8:
                parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                int iD = ((p0.b) this).f323553d.d(new p0.c(b.c(parcel.readStrongBinder())), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(iD);
                return true;
            case 9:
                parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                boolean zG = ((p0.b) this).f323553d.g(new p0.c(b.c(parcel.readStrongBinder())), parcel.readInt(), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zG ? 1 : 0);
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
