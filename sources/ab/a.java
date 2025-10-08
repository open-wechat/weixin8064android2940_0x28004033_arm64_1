package ab;

import android.os.IBinder;
import android.os.Parcel;
import java.util.Map;

/* loaded from: classes15.dex */
public class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f2126d;

    public a(IBinder iBinder) {
        this.f2126d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f2126d;
    }

    public String c(Map map) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.nfc.sdk.service.IHwTransitOpenService");
            parcelObtain.writeMap(map);
            this.f2126d.transact(10, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String d(Map map) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.nfc.sdk.service.IHwTransitOpenService");
            parcelObtain.writeMap(map);
            this.f2126d.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String e(Map map) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.nfc.sdk.service.IHwTransitOpenService");
            parcelObtain.writeMap(map);
            this.f2126d.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String g(Map map) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.nfc.sdk.service.IHwTransitOpenService");
            parcelObtain.writeMap(map);
            this.f2126d.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String h(Map map) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.nfc.sdk.service.IHwTransitOpenService");
            parcelObtain.writeMap(map);
            this.f2126d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String i(String str, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.nfc.sdk.service.IHwTransitOpenService");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            this.f2126d.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String j(Map map) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.nfc.sdk.service.IHwTransitOpenService");
            parcelObtain.writeMap(map);
            this.f2126d.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String k(Map map) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.nfc.sdk.service.IHwTransitOpenService");
            parcelObtain.writeMap(map);
            this.f2126d.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
