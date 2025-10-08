package com.tencent.mm.plugin.magicbrush;

import android.os.IBinder;
import android.os.Parcel;
import android.view.Surface;

/* loaded from: classes8.dex */
public class c4 implements e4 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f139167d;

    public c4(IBinder iBinder) {
        this.f139167d = iBinder;
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void D6(String str, boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f139167d.transact(14, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void G3(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            this.f139167d.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public String K7() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            this.f139167d.transact(15, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void N7(String str, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            this.f139167d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void Oe(String str, u3 u3Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeStrongInterface(u3Var);
            this.f139167d.transact(13, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void P3(String str, MBBuildConfig mBBuildConfig) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            if (mBBuildConfig != null) {
                parcelObtain.writeInt(1);
                mBBuildConfig.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f139167d.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void Zd(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            this.f139167d.transact(11, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f139167d;
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void e7(String str, String str2, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeInt(i16);
            this.f139167d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void ef(String str, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            this.f139167d.transact(12, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void k3(String str, int i16, Surface surface, int i17, int i18) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            if (surface != null) {
                parcelObtain.writeInt(1);
                surface.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            this.f139167d.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void le(String str, int i16, int i17, int i18, long j16, int[] iArr, float[] fArr, float[] fArr2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeLong(j16);
            parcelObtain.writeIntArray(iArr);
            parcelObtain.writeFloatArray(fArr);
            parcelObtain.writeFloatArray(fArr2);
            this.f139167d.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void lh(String str, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            this.f139167d.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void se(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            this.f139167d.transact(10, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void u7(String str, int i16, int i17, int i18) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            this.f139167d.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void w6(String str, int i16, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeString(str2);
            this.f139167d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
