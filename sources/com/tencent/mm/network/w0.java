package com.tencent.mm.network;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import tq4.wf;
import tq4.zf;

/* loaded from: classes11.dex */
public abstract class w0 extends Binder implements z0 {
    public w0() {
        attachInterface(this, "com.tencent.mm.network.IReqResp_AIDL");
    }

    public static z0 c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.network.IReqResp_AIDL");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof z0)) ? new x0(iBinder) : (z0) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, final Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.network.IReqResp_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.network.IReqResp_AIDL");
            return true;
        }
        r pVar = null;
        switch (i16) {
            case 1:
                ((com.tencent.mm.modelbase.y2) this).p6(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 2:
                int type = ((com.tencent.mm.modelbase.y2) this).getType();
                parcel2.writeNoException();
                parcel2.writeInt(type);
                return true;
            case 3:
                String uri = ((com.tencent.mm.modelbase.y2) this).getUri();
                parcel2.writeNoException();
                parcel2.writeString(uri);
                return true;
            case 4:
                zf zfVar = ((com.tencent.mm.modelbase.y2) this).f66745g;
                parcel2.writeNoException();
                parcel2.writeStrongInterface(zfVar);
                return true;
            case 5:
                wf wfVar = ((com.tencent.mm.modelbase.y2) this).f66744f;
                parcel2.writeNoException();
                parcel2.writeStrongInterface(wfVar);
                return true;
            case 6:
                ((com.tencent.mm.modelbase.y2) this).Ye(j0.c(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 7:
                int iC2 = ((com.tencent.mm.modelbase.y2) this).c2();
                parcel2.writeNoException();
                parcel2.writeInt(iC2);
                return true;
            case 8:
                boolean isUserCmd = ((com.tencent.mm.modelbase.y2) this).f66742d.getIsUserCmd();
                parcel2.writeNoException();
                parcel2.writeInt(isUserCmd ? 1 : 0);
                return true;
            case 9:
                int options = ((com.tencent.mm.modelbase.y2) this).f66742d.getOptions();
                parcel2.writeNoException();
                parcel2.writeInt(options);
                return true;
            case 10:
                ((com.tencent.mm.modelbase.y2) this).f66742d.setConnectionInfo(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                ((com.tencent.mm.modelbase.y2) this).q2(j0.c(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 12:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.network.IAccInfo_AIDL");
                    pVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof r)) ? new p(strongBinder) : (r) iInterfaceQueryLocalInterface;
                }
                ((com.tencent.mm.modelbase.y2) this).xd(pVar, j0.c(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 13:
                int iHb = ((com.tencent.mm.modelbase.y2) this).Hb();
                parcel2.writeNoException();
                parcel2.writeInt(iHb);
                return true;
            case 14:
                int timeOut = ((com.tencent.mm.modelbase.y2) this).f66742d.getTimeOut();
                parcel2.writeNoException();
                parcel2.writeInt(timeOut);
                return true;
            case 15:
                boolean zIsSingleSession = ((com.tencent.mm.modelbase.y2) this).isSingleSession();
                parcel2.writeNoException();
                parcel2.writeInt(zIsSingleSession ? 1 : 0);
                return true;
            case 16:
                ((com.tencent.mm.modelbase.y2) this).setSingleSession(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 17:
                boolean isLongPolling = ((com.tencent.mm.modelbase.y2) this).f66742d.getIsLongPolling();
                parcel2.writeNoException();
                parcel2.writeInt(isLongPolling ? 1 : 0);
                return true;
            case 18:
                boolean zKeepAlive = ((com.tencent.mm.modelbase.y2) this).f66742d.keepAlive();
                parcel2.writeNoException();
                parcel2.writeInt(zKeepAlive ? 1 : 0);
                return true;
            case 19:
                int longPollingTimeout = ((com.tencent.mm.modelbase.y2) this).f66742d.getLongPollingTimeout();
                parcel2.writeNoException();
                parcel2.writeInt(longPollingTimeout);
                return true;
            case 20:
                int newExtFlags = ((com.tencent.mm.modelbase.y2) this).getNewExtFlags();
                parcel2.writeNoException();
                parcel2.writeInt(newExtFlags);
                return true;
            case 21:
                byte[] transHeader = ((com.tencent.mm.modelbase.y2) this).getTransHeader();
                parcel2.writeNoException();
                parcel2.writeByteArray(transHeader);
                return true;
            case 22:
                String strSf = ((com.tencent.mm.modelbase.y2) this).Sf();
                parcel2.writeNoException();
                parcel2.writeString(strSf);
                return true;
            case 23:
                String strI6 = ((com.tencent.mm.modelbase.y2) this).I6();
                parcel2.writeNoException();
                parcel2.writeString(strI6);
                return true;
            case 24:
                ((com.tencent.mm.modelbase.y2) this).setEncryptAlgo(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 25:
                int encryptAlgo = ((com.tencent.mm.modelbase.y2) this).f66742d.getEncryptAlgo();
                parcel2.writeNoException();
                parcel2.writeInt(encryptAlgo);
                return true;
            case 26:
                ((com.tencent.mm.modelbase.y2) this).setReqHost(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 27:
                String reqHost = ((com.tencent.mm.modelbase.y2) this).f66742d.getReqHost();
                parcel2.writeNoException();
                parcel2.writeString(reqHost);
                return true;
            case 28:
                ((com.tencent.mm.modelbase.y2) this).f66742d.setNewDNSBusinessType(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 29:
                int newDNSBusinessType = ((com.tencent.mm.modelbase.y2) this).f66742d.getNewDNSBusinessType();
                parcel2.writeNoException();
                parcel2.writeInt(newDNSBusinessType);
                return true;
            case 30:
                ReqInfo reqInfoVb = ((com.tencent.mm.modelbase.y2) this).vb();
                parcel2.writeNoException();
                y0.a(parcel2, reqInfoVb, 1);
                return true;
            case 31:
                ReqInfo reqInfoXe = ((com.tencent.mm.modelbase.y2) this).Xe(parcel.readInt());
                parcel2.writeNoException();
                y0.a(parcel2, reqInfoXe, 1);
                return true;
            case 32:
                RespInfo respInfoLd = ((com.tencent.mm.modelbase.y2) this).Ld(parcel.createByteArray());
                parcel2.writeNoException();
                y0.a(parcel2, respInfoLd, 1);
                return true;
            case 33:
                ReqToBufRes reqToBufResN8 = ((com.tencent.mm.modelbase.y2) this).n8(parcel.readInt(), parcel.createByteArray(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.createByteArray(), parcel.createByteArray(), parcel.createByteArray(), parcel.readInt(), parcel.readInt() != 0, parcel.createByteArray(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
                parcel2.writeNoException();
                y0.a(parcel2, reqToBufResN8, 1);
                return true;
            case 34:
                BufToRespRes bufToRespResLb = ((com.tencent.mm.modelbase.y2) this).lb(parcel.readInt(), parcel.createByteArray());
                parcel2.writeNoException();
                y0.a(parcel2, bufToRespResLb, 1);
                return true;
            case 35:
                int i18 = parcel.readInt();
                final Map map = i18 >= 0 ? new HashMap() : null;
                IntStream.range(0, i18).forEach(new IntConsumer() { // from class: com.tencent.mm.network.w0$$a
                    @Override // java.util.function.IntConsumer
                    public final void accept(int i19) {
                        Parcel parcel3 = parcel;
                        map.put(parcel3.readString(), parcel3.readString());
                    }
                });
                ((com.tencent.mm.modelbase.y2) this).t9(map);
                parcel2.writeNoException();
                return true;
            case 36:
                boolean zIsBindCellular = ((com.tencent.mm.modelbase.y2) this).f66742d.isBindCellular();
                parcel2.writeNoException();
                parcel2.writeInt(zIsBindCellular ? 1 : 0);
                return true;
            case 37:
                ((com.tencent.mm.modelbase.y2) this).f66742d.setBindCellular(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
