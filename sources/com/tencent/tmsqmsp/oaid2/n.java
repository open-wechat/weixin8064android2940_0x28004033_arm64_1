package com.tencent.tmsqmsp.oaid2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes15.dex */
public interface n extends IInterface {

    /* loaded from: classes11.dex */
    public static abstract class a extends Binder implements n {

        /* renamed from: com.tencent.tmsqmsp.oaid2.n$a$a, reason: collision with other inner class name */
        public static class C0067a implements n {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f202230a;

            public C0067a(IBinder iBinder) {
                this.f202230a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f202230a;
            }

            @Override // com.tencent.tmsqmsp.oaid2.n
            public boolean b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                boolean z16 = true;
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    this.f202230a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() == 0) {
                        z16 = false;
                    }
                } catch (Exception unused) {
                } catch (Throwable th6) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th6;
                }
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return z16;
            }

            @Override // com.tencent.tmsqmsp.oaid2.n
            public String c() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    this.f202230a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable unused) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return "";
                }
            }

            @Override // com.tencent.tmsqmsp.oaid2.n
            public String i() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    this.f202230a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable unused) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return "";
                }
            }
        }

        public static n a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof n)) ? new C0067a(iBinder) : (n) iInterfaceQueryLocalInterface;
        }
    }

    boolean b();

    String c();

    String i();
}
