package com.tencent.mm.network;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.Map;
import java.util.function.BiConsumer;
import tq4.uf;
import tq4.vf;
import tq4.wf;
import tq4.xf;
import tq4.yf;
import tq4.zf;

/* loaded from: classes11.dex */
public class x0 implements z0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f68037d;

    public x0(IBinder iBinder) {
        this.f68037d = iBinder;
    }

    @Override // com.tencent.mm.network.z0
    public int Hb() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(13, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public String I6() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(23, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public RespInfo Ld(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeByteArray(bArr);
            this.f68037d.transact(32, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return (RespInfo) y0.b(parcelObtain2, RespInfo.CREATOR);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public String Sf() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(22, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public ReqInfo Xe(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeInt(i16);
            this.f68037d.transact(31, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return (ReqInfo) y0.b(parcelObtain2, ReqInfo.CREATOR);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public void Ye(k0 k0Var, int i16, int i17) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeStrongInterface(k0Var);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            this.f68037d.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f68037d;
    }

    @Override // com.tencent.mm.network.z0
    public int c2() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public int getNewExtFlags() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(20, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public wf getReqObj() {
        wf ufVar;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            IBinder strongBinder = parcelObtain2.readStrongBinder();
            int i16 = vf.f366681d;
            if (strongBinder == null) {
                ufVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.protocal.IMMBaseReq_AIDL");
                ufVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof wf)) ? new uf(strongBinder) : (wf) iInterfaceQueryLocalInterface;
            }
            return ufVar;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public zf getRespObj() {
        zf yfVar;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            IBinder strongBinder = parcelObtain2.readStrongBinder();
            int i16 = xf.f366695d;
            if (strongBinder == null) {
                yfVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.protocal.IMMBaseResp_AIDL");
                yfVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof zf)) ? new yf(strongBinder) : (zf) iInterfaceQueryLocalInterface;
            }
            return yfVar;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public byte[] getTransHeader() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(21, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.createByteArray();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public int getType() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public String getUri() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public boolean isSingleSession() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(15, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public BufToRespRes lb(int i16, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeInt(i16);
            parcelObtain.writeByteArray(bArr);
            this.f68037d.transact(34, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return (BufToRespRes) y0.b(parcelObtain2, BufToRespRes.CREATOR);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public ReqToBufRes n8(int i16, byte[] bArr, String str, int i17, int i18, int i19, int i26, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i27, boolean z16, byte[] bArr5, boolean z17, int i28, boolean z18, boolean z19, boolean z26) throws Throwable {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeInt(i16);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeInt(i19);
            parcelObtain.writeInt(i26);
            parcelObtain.writeByteArray(bArr2);
            parcelObtain.writeByteArray(bArr3);
            parcelObtain.writeByteArray(bArr4);
            parcelObtain.writeInt(i27);
            int i29 = 1;
            parcelObtain.writeInt(z16 ? 1 : 0);
            parcelObtain.writeByteArray(bArr5);
            parcelObtain.writeInt(z17 ? 1 : 0);
            parcelObtain.writeInt(i28);
            parcelObtain.writeInt(z18 ? 1 : 0);
            parcelObtain.writeInt(z19 ? 1 : 0);
            if (!z26) {
                i29 = 0;
            }
            parcelObtain.writeInt(i29);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            this.f68037d.transact(33, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            ReqToBufRes reqToBufRes = (ReqToBufRes) y0.b(parcelObtain2, ReqToBufRes.CREATOR);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return reqToBufRes;
        } catch (Throwable th7) {
            th = th7;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // com.tencent.mm.network.z0
    public void p6(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeInt(i16);
            this.f68037d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public void q2(k0 k0Var, int i16, int i17, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeStrongInterface(k0Var);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeString(str);
            this.f68037d.transact(11, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public void setEncryptAlgo(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeInt(i16);
            this.f68037d.transact(24, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public void setReqHost(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeString(str);
            this.f68037d.transact(26, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public void setSingleSession(boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f68037d.transact(16, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public void t9(Map map) {
        final Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            if (map == null) {
                parcelObtain.writeInt(-1);
            } else {
                parcelObtain.writeInt(map.size());
                map.forEach(new BiConsumer() { // from class: com.tencent.mm.network.x0$$a
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        Parcel parcel = parcelObtain;
                        parcel.writeString((String) obj);
                        parcel.writeString((String) obj2);
                    }
                });
            }
            this.f68037d.transact(35, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public ReqInfo vb() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            this.f68037d.transact(30, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return (ReqInfo) y0.b(parcelObtain2, ReqInfo.CREATOR);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.z0
    public void xd(r rVar, k0 k0Var, int i16, int i17) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IReqResp_AIDL");
            parcelObtain.writeStrongInterface(rVar);
            parcelObtain.writeStrongInterface(k0Var);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            this.f68037d.transact(12, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
