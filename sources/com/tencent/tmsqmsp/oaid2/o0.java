package com.tencent.tmsqmsp.oaid2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public interface o0 extends IInterface {

    public static abstract class a extends Binder implements o0 {

        /* renamed from: com.tencent.tmsqmsp.oaid2.o0$a$a, reason: collision with other inner class name */
        public static class C0068a implements o0 {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f202238a;

            public C0068a(IBinder iBinder) {
                this.f202238a = iBinder;
            }

            public String a(String str, String str2, String str3) {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f202238a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Throwable unused) {
                    string = "";
                }
                try {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable unused2) {
                }
                return string;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f202238a;
            }
        }

        public static o0 a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof o0)) ? new C0068a(iBinder) : (o0) iInterfaceQueryLocalInterface;
        }
    }
}
