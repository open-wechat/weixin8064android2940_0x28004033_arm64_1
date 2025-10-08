package tq4;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.util.HashMap;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;

/* loaded from: classes11.dex */
public abstract class xf extends Binder implements zf {

    /* renamed from: d */
    public static final /* synthetic */ int f366695d = 0;

    public xf() {
        attachInterface(this, "com.tencent.mm.protocal.IMMBaseResp_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, final Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.protocal.IMMBaseResp_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.protocal.IMMBaseResp_AIDL");
            return true;
        }
        switch (i16) {
            case 1:
                boolean zYc = ((com.tencent.mm.modelbase.b3) this).yc(parcel.readInt(), parcel.createByteArray(), parcel.createByteArray(), parcel.readLong());
                parcel2.writeNoException();
                parcel2.writeInt(zYc ? 1 : 0);
                return true;
            case 2:
                byte[] bArr = ((com.tencent.mm.modelbase.b3) this).f66493g;
                parcel2.writeNoException();
                parcel2.writeByteArray(bArr);
                return true;
            case 3:
                ((com.tencent.mm.modelbase.b3) this).f66491e.setRetCode(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 4:
                int iZ7 = ((com.tencent.mm.modelbase.b3) this).z7();
                parcel2.writeNoException();
                parcel2.writeInt(iZ7);
                return true;
            case 5:
                int iSa = ((com.tencent.mm.modelbase.b3) this).Sa();
                parcel2.writeNoException();
                parcel2.writeInt(iSa);
                return true;
            case 6:
                String errMsg = ((com.tencent.mm.modelbase.b3) this).getErrMsg();
                parcel2.writeNoException();
                parcel2.writeString(errMsg);
                return true;
            case 7:
                ((com.tencent.mm.modelbase.b3) this).f66491e.setErrMsg(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 8:
                byte[] bArrP = ((com.tencent.mm.modelbase.b3) this).p(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrP);
                return true;
            case 9:
                byte[] bArrHg = ((com.tencent.mm.modelbase.b3) this).Hg();
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrHg);
                return true;
            case 10:
                byte[] bArrQ = ((com.tencent.mm.modelbase.b3) this).q();
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrQ);
                return true;
            case 11:
                int uin = ((com.tencent.mm.modelbase.b3) this).getUin();
                parcel2.writeNoException();
                parcel2.writeInt(uin);
                return true;
            case 12:
                String strO = ((com.tencent.mm.modelbase.b3) this).o();
                parcel2.writeNoException();
                parcel2.writeString(strO);
                return true;
            case 13:
                int cmdId = ((com.tencent.mm.modelbase.b3) this).f66491e.getCmdId();
                parcel2.writeNoException();
                parcel2.writeInt(cmdId);
                return true;
            case 14:
                String strKe = ((com.tencent.mm.modelbase.b3) this).ke();
                parcel2.writeNoException();
                parcel2.writeString(strKe);
                return true;
            case 15:
                String strF9 = ((com.tencent.mm.modelbase.b3) this).F9();
                parcel2.writeNoException();
                parcel2.writeString(strF9);
                return true;
            case 16:
                int iA5 = ((com.tencent.mm.modelbase.b3) this).A5();
                parcel2.writeNoException();
                parcel2.writeInt(iA5);
                return true;
            case 17:
                byte[] bArrL5 = ((com.tencent.mm.modelbase.b3) this).l5();
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrL5);
                return true;
            case 18:
                ((com.tencent.mm.modelbase.b3) this).u8(parcel.createByteArray());
                parcel2.writeNoException();
                return true;
            case 19:
                int serverSequenceId = ((com.tencent.mm.modelbase.b3) this).f66491e.getServerSequenceId();
                parcel2.writeNoException();
                parcel2.writeInt(serverSequenceId);
                return true;
            case 20:
                byte[] bArrAh = ((com.tencent.mm.modelbase.b3) this).Ah();
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrAh);
                return true;
            case 21:
                int i18 = parcel.readInt();
                final HashMap map = i18 < 0 ? null : new HashMap();
                IntStream.range(0, i18).forEach(new IntConsumer() { // from class: tq4.xf$$a
                    @Override // java.util.function.IntConsumer
                    public final void accept(int i19) {
                        Parcel parcel3 = parcel;
                        map.put(parcel3.readString(), parcel3.readString());
                    }
                });
                ((com.tencent.mm.modelbase.b3) this).f66491e.setMMNativeNetTaskAdapterProfile(map);
                parcel2.writeNoException();
                return true;
            case 22:
                int iHc = ((com.tencent.mm.modelbase.b3) this).hc();
                parcel2.writeNoException();
                parcel2.writeInt(iHc);
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
