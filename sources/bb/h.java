package bb;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class h implements j {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f13965d;

    public h(IBinder iBinder) {
        this.f13965d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f13965d;
    }

    public void c(g gVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.securitymgr.IAuthenticationService");
            parcelObtain.writeStrongBinder(gVar != null ? gVar.asBinder() : null);
            this.f13965d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public int[] d(g gVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.securitymgr.IAuthenticationService");
            parcelObtain.writeStrongBinder(gVar != null ? gVar.asBinder() : null);
            this.f13965d.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.createIntArray();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public void e(g gVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.securitymgr.IAuthenticationService");
            parcelObtain.writeStrongBinder(gVar != null ? gVar.asBinder() : null);
            this.f13965d.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public int g(g gVar, int[] iArr, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.securitymgr.IAuthenticationService");
            parcelObtain.writeStrongBinder(gVar != null ? gVar.asBinder() : null);
            parcelObtain.writeIntArray(iArr);
            parcelObtain.writeByteArray(bArr);
            this.f13965d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
