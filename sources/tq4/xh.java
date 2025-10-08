package tq4;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class xh extends Binder implements yh {
    public xh() {
        attachInterface(this, "com.tencent.mm.protocal.MMSyncCheckCoder_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        byte[] protoBuf;
        int i18;
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.protocal.MMSyncCheckCoder_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.protocal.MMSyncCheckCoder_AIDL");
            return true;
        }
        if (i16 == 1) {
            rg0.r rVar = (rg0.r) this;
            if (rg0.j1.a()) {
                uh uhVar = new uh();
                rg0.j1.i();
                uhVar.f366676d = rg0.j1.b().h();
                uhVar.f366673a = dv0.e2.f216291a.a();
                uhVar.f366674b = a.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                uhVar.f366675c = vs4.c.f385905a ? 1 : 2;
                try {
                    protoBuf = uhVar.toProtoBuf();
                    rVar.f345574d = uhVar.f366677e;
                } catch (Exception e16) {
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MMKernel.CoreNetwork", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                }
                parcel2.writeNoException();
                parcel2.writeByteArray(protoBuf);
            } else {
                protoBuf = null;
                parcel2.writeNoException();
                parcel2.writeByteArray(protoBuf);
            }
        } else if (i16 == 2) {
            byte[] bArr = ((rg0.r) this).f345574d;
            parcel2.writeNoException();
            parcel2.writeByteArray(bArr);
        } else {
            if (i16 != 3) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            byte[] bArrCreateByteArray = parcel.createByteArray();
            vh vhVar = new vh();
            try {
                vhVar.fromProtoBuf(bArrCreateByteArray);
                i18 = (int) vhVar.f366683a;
            } catch (Exception e17) {
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MMKernel.CoreNetwork", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e17));
                i18 = 0;
            }
            parcel2.writeNoException();
            parcel2.writeInt(i18);
        }
        return true;
    }
}
