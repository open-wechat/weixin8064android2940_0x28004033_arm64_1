package com.tencent.mm.plugin.magicbrush;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class s3 implements u3 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f139379d;

    public s3(IBinder iBinder) {
        this.f139379d = iBinder;
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void A7(String str, int i16, boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f139379d.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void Af(String str, int i16, int i17, int i18, int i19, int i26, int i27) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeInt(i19);
            parcelObtain.writeInt(i26);
            parcelObtain.writeInt(i27);
            this.f139379d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void Rb(String str, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            this.f139379d.transact(13, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void X4(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            this.f139379d.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public String Y8(String str, String str2, String str3, String str4) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            parcelObtain.writeString(str4);
            this.f139379d.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void aa(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            this.f139379d.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f139379d;
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void e9(String str, int i16, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeFloatArray(fArr);
            parcelObtain.writeFloatArray(fArr2);
            parcelObtain.writeFloatArray(fArr3);
            parcelObtain.writeFloatArray(fArr4);
            this.f139379d.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void ge(String str, int i16, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeString(str2);
            this.f139379d.transact(14, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void l(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            this.f139379d.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void w8(String str, int i16, int i17, int i18, int i19, int i26, int i27) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeInt(i19);
            parcelObtain.writeInt(i26);
            parcelObtain.writeInt(i27);
            this.f139379d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void x8(String str, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            this.f139379d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void y8(String str, boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f139379d.transact(11, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void ya(String str, String str2, String str3, String str4, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            parcelObtain.writeString(str4);
            parcelObtain.writeInt(i16);
            this.f139379d.transact(10, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void yg(String str, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            this.f139379d.transact(12, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
