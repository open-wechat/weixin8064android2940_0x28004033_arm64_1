package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import sa.a0;

/* loaded from: classes11.dex */
public class zzi implements Parcelable {
    public static final Parcelable.Creator<zzi> CREATOR = new a0();

    /* renamed from: d */
    public final Messenger f26297d;

    public zzi(IBinder iBinder) {
        this.f26297d = new Messenger(iBinder);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Messenger messenger = this.f26297d;
            messenger.getClass();
            IBinder binder = messenger.getBinder();
            Messenger messenger2 = ((zzi) obj).f26297d;
            messenger2.getClass();
            return binder.equals(messenger2.getBinder());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public int hashCode() {
        Messenger messenger = this.f26297d;
        messenger.getClass();
        return messenger.getBinder().hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        Messenger messenger = this.f26297d;
        messenger.getClass();
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
