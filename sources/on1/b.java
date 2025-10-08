package on1;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskState;

/* loaded from: classes9.dex */
public abstract class b extends Binder implements c {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f321088d = 0;

    public b() {
        attachInterface(this, "com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadService");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadService");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadService");
            return true;
        }
        f dVar = null;
        f dVar2 = null;
        switch (i16) {
            case 1:
                int iI2 = i2(parcel.readInt() != 0 ? CDNTaskInfo.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(iI2);
                return true;
            case 2:
                int iX8 = X8(parcel.readInt() != 0 ? CDNTaskInfo.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(iX8);
                return true;
            case 3:
                boolean zLd = ld(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zLd ? 1 : 0);
                return true;
            case 4:
                boolean zX9 = x9(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zX9 ? 1 : 0);
                return true;
            case 5:
                CDNTaskState cDNTaskStateK5 = K5(parcel.readString());
                parcel2.writeNoException();
                if (cDNTaskStateK5 != null) {
                    parcel2.writeInt(1);
                    cDNTaskStateK5.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 6:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadServiceCallback");
                    dVar2 = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof f)) ? new d(strongBinder) : (f) iInterfaceQueryLocalInterface;
                }
                Ke(dVar2);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadServiceCallback");
                    dVar = (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof f)) ? new d(strongBinder2) : (f) iInterfaceQueryLocalInterface2;
                }
                K1(dVar);
                parcel2.writeNoException();
                return true;
            case 8:
                g8(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 9:
                Ka();
                parcel2.writeNoException();
                return true;
            case 10:
                D4();
                parcel2.writeNoException();
                return true;
            case 11:
                we();
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
