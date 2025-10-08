package android.support.v4.media.session;

import android.os.IBinder;
import android.os.Parcel;
import android.view.KeyEvent;

/* loaded from: classes11.dex */
public class d implements f {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f4825d;

    public d(IBinder iBinder) {
        this.f4825d = iBinder;
    }

    @Override // android.support.v4.media.session.f
    public void C5(c cVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeStrongBinder(cVar != null ? cVar.asBinder() : null);
            if (!this.f4825d.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i16 = e.f4834d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f4825d;
    }

    @Override // android.support.v4.media.session.f
    public boolean sb(KeyEvent keyEvent) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (keyEvent != null) {
                parcelObtain.writeInt(1);
                keyEvent.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.f4825d.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i16 = e.f4834d;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
