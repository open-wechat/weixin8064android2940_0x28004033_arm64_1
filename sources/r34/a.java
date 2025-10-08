package r34;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL;

/* loaded from: classes11.dex */
public class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f341775d;

    public a(IBinder iBinder) {
        this.f341775d = iBinder;
    }

    @Override // r34.c
    public int T4(ILiveConEngineCallback_AIDL iLiveConEngineCallback_AIDL, int i16, int i17, int i18, long j16, int[] iArr, int[] iArr2, int i19, String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
            parcelObtain.writeStrongInterface(iLiveConEngineCallback_AIDL);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeLong(j16);
            parcelObtain.writeIntArray(iArr);
            parcelObtain.writeIntArray(iArr2);
            parcelObtain.writeInt(i19);
            parcelObtain.writeStringArray(strArr);
            this.f341775d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // r34.c
    public n U5(h hVar) {
        n lVar;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
            parcelObtain.writeStrongInterface(hVar);
            this.f341775d.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            IBinder strongBinder = parcelObtain2.readStrongBinder();
            int i16 = m.f341801d;
            if (strongBinder == null) {
                lVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.talkroom.component.ITalkRoomPlayer_AIDL");
                lVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof n)) ? new l(strongBinder) : (n) iInterfaceQueryLocalInterface;
            }
            return lVar;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // r34.c
    public int Vf(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
            parcelObtain.writeInt(i16);
            this.f341775d.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // r34.c
    public int W7() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
            this.f341775d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // r34.c
    public k Y3() {
        k iVar;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
            this.f341775d.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            IBinder strongBinder = parcelObtain2.readStrongBinder();
            int i16 = j.f341799d;
            if (strongBinder == null) {
                iVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.talkroom.component.IMicRecoder_AIDL");
                iVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof k)) ? new i(strongBinder) : (k) iInterfaceQueryLocalInterface;
            }
            return iVar;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // r34.c
    public int a7() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
            this.f341775d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f341775d;
    }

    @Override // r34.c
    public int hg() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
            this.f341775d.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // r34.c
    public byte[] v1(int[] iArr, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
            parcelObtain.writeInt(iArr.length);
            parcelObtain.writeString(str);
            this.f341775d.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            byte[] bArrCreateByteArray = parcelObtain2.createByteArray();
            parcelObtain2.readIntArray(iArr);
            return bArrCreateByteArray;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
