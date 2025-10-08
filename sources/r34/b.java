package r34;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL;

/* loaded from: classes11.dex */
public abstract class b extends Binder implements c {

    /* renamed from: d */
    public static final /* synthetic */ int f341795d = 0;

    public b() {
        attachInterface(this, "com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
            return true;
        }
        ILiveConEngineCallback_AIDL dVar = null;
        h fVar = null;
        switch (i16) {
            case 1:
                int iA7 = ((y) this).a7();
                parcel2.writeNoException();
                parcel2.writeInt(iA7);
                return true;
            case 2:
                int iW7 = ((y) this).W7();
                parcel2.writeNoException();
                parcel2.writeInt(iW7);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL");
                    dVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILiveConEngineCallback_AIDL)) ? new d(strongBinder) : (ILiveConEngineCallback_AIDL) iInterfaceQueryLocalInterface;
                }
                int iT4 = ((y) this).T4(dVar, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.createIntArray(), parcel.createIntArray(), parcel.readInt(), parcel.createStringArray());
                parcel2.writeNoException();
                parcel2.writeInt(iT4);
                return true;
            case 4:
                int iVf = ((y) this).Vf(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(iVf);
                return true;
            case 5:
                int iHg = ((y) this).hg();
                parcel2.writeNoException();
                parcel2.writeInt(iHg);
                return true;
            case 6:
                int i18 = parcel.readInt();
                int[] iArr = i18 >= 0 ? new int[i18] : null;
                byte[] bArrV1 = ((y) this).v1(iArr, parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrV1);
                parcel2.writeIntArray(iArr);
                return true;
            case 7:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.tencent.mm.plugin.talkroom.component.IMemberUpdateCallback_AIDL");
                    fVar = (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof h)) ? new f(strongBinder2) : (h) iInterfaceQueryLocalInterface2;
                }
                n nVarU5 = ((y) this).U5(fVar);
                parcel2.writeNoException();
                parcel2.writeStrongInterface(nVarU5);
                return true;
            case 8:
                k kVarY3 = ((y) this).Y3();
                parcel2.writeNoException();
                parcel2.writeStrongInterface(kVarY3);
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
