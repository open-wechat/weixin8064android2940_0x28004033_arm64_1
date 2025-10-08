package android.support.v4.media.session;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f4823d;

    public a(IBinder iBinder) {
        this.f4823d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f4823d;
    }

    @Override // android.support.v4.media.session.c
    public void sh(PlaybackStateCompat playbackStateCompat) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if (playbackStateCompat != null) {
                parcelObtain.writeInt(1);
                playbackStateCompat.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.f4823d.transact(3, parcelObtain, null, 1)) {
                int i16 = b.f4824d;
            }
        } finally {
            parcelObtain.recycle();
        }
    }
}
