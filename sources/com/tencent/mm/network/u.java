package com.tencent.mm.network;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;
import tq4.yh;

/* loaded from: classes10.dex */
public class u implements v {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f68005d;

    public u(IBinder iBinder) {
        this.f68005d = iBinder;
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void A() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(33, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v
    /* renamed from: B */
    public r mo99B() {
        r pVar;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            IBinder strongBinder = parcelObtain2.readStrongBinder();
            int i16 = q.f67983d;
            if (strongBinder == null) {
                pVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.network.IAccInfo_AIDL");
                pVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof r)) ? new p(strongBinder) : (r) iInterfaceQueryLocalInterface;
            }
            return pVar;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void C(long j16, long j17) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeLong(j16);
            parcelObtain.writeLong(j17);
            this.f68005d.transact(31, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v
    public void Ce(yh yhVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeStrongInterface(yhVar);
            this.f68005d.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void D(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            this.f68005d.transact(37, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int E(z0 z0Var, o0 o0Var, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeStrongInterface(z0Var);
            parcelObtain.writeStrongInterface(o0Var);
            parcelObtain.writeInt(i16);
            this.f68005d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public String[] E0(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            this.f68005d.transact(52, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.createStringArray();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public String[] F() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(49, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.createStringArray();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int F0(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(i16);
            this.f68005d.transact(26, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public long G() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(58, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readLong();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public byte[] H(int i16, int i17) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            this.f68005d.transact(62, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.createByteArray();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int I0(String str, int i16, int i17, List list) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            this.f68005d.transact(20, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            int i18 = parcelObtain2.readInt();
            parcelObtain2.readStringList(list);
            return i18;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void J(boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f68005d.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void K(cx0.c cVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeStrongInterface(cVar);
            this.f68005d.transact(14, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void L() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(50, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void L0(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            this.f68005d.transact(47, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v
    public void Mc(y yVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeStrongInterface(yVar);
            this.f68005d.transact(36, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void N(boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f68005d.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void O(boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f68005d.transact(45, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int O0(String str, int i16, long j16, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeLong(j16);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            this.f68005d.transact(24, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void R0() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(41, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public String[] S0(boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f68005d.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.createStringArray();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void T(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(i16);
            this.f68005d.transact(53, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v
    public h0 Tg() {
        h0 f0Var;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(16, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            IBinder strongBinder = parcelObtain2.readStrongBinder();
            int i16 = g0.f67854d;
            if (strongBinder == null) {
                f0Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.network.INetworkEvent_AIDL");
                f0Var = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof h0)) ? new f0(strongBinder) : (h0) iInterfaceQueryLocalInterface;
            }
            return f0Var;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int U() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(51, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public boolean W() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(13, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void W0(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(i16);
            this.f68005d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void Y0(String str, String str2, int[] iArr, int[] iArr2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeIntArray(iArr);
            parcelObtain.writeIntArray(iArr2);
            this.f68005d.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void a0(String[] strArr, String[] strArr2, int[] iArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeStringArray(strArr);
            parcelObtain.writeStringArray(strArr2);
            parcelObtain.writeIntArray(iArr);
            this.f68005d.transact(22, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int ackActionNotify(String str, long j16, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            parcelObtain.writeLong(j16);
            parcelObtain.writeInt(i16);
            this.f68005d.transact(56, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void addMMNetCommonCallback(b0 b0Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeStrongInterface(b0Var);
            this.f68005d.transact(59, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f68005d;
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void d1(boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f68005d.transact(40, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int doLiveSpeedTest(String str, int i16, int i17, int i18, int i19, byte[] bArr, byte[] bArr2, c1 c1Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeInt(i19);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeByteArray(bArr2);
            parcelObtain.writeStrongInterface(c1Var);
            this.f68005d.transact(57, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void e0() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(27, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void f0(boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f68005d.transact(44, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void g1(String str, String str2, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeInt(i16);
            this.f68005d.transact(61, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int getHostByName(String str, List list) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            this.f68005d.transact(17, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            int i16 = parcelObtain2.readInt();
            parcelObtain2.readStringList(list);
            return i16;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void h1(String str, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            this.f68005d.transact(54, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void i1(boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f68005d.transact(39, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void l0(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            this.f68005d.transact(43, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v
    public void mc(f1 f1Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeStrongInterface(f1Var);
            this.f68005d.transact(35, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public String q0() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(29, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void removeMMNetCommonCallback(b0 b0Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeStrongInterface(b0Var);
            this.f68005d.transact(60, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void reset() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public String s0() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void simpleTestCommand(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            this.f68005d.transact(55, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int t0(String str, boolean z16, List list) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f68005d.transact(19, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            int i16 = parcelObtain2.readInt();
            parcelObtain2.readStringList(list);
            return i16;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void u() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(28, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void v(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            this.f68005d.transact(15, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void w(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeString(str);
            this.f68005d.transact(21, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void x(boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f68005d.transact(38, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int y(int[] iArr, boolean z16, long j16, int i16, int i17, String str, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeIntArray(iArr);
            parcelObtain.writeInt(z16 ? 1 : 0);
            parcelObtain.writeLong(j16);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            this.f68005d.transact(25, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void y0() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            this.f68005d.transact(32, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.v
    public void zf(e0 e0Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IDispatcher_AIDL");
            parcelObtain.writeStrongInterface(e0Var);
            this.f68005d.transact(42, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
