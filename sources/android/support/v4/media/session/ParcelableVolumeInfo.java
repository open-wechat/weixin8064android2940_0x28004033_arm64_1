package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new z();

    /* renamed from: d */
    public final int f4802d;

    /* renamed from: e */
    public final int f4803e;

    /* renamed from: f */
    public final int f4804f;

    /* renamed from: g */
    public final int f4805g;

    /* renamed from: h */
    public final int f4806h;

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f4802d = parcel.readInt();
        this.f4804f = parcel.readInt();
        this.f4805g = parcel.readInt();
        this.f4806h = parcel.readInt();
        this.f4803e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f4802d);
        parcel.writeInt(this.f4804f);
        parcel.writeInt(this.f4805g);
        parcel.writeInt(this.f4806h);
        parcel.writeInt(this.f4803e);
    }
}
