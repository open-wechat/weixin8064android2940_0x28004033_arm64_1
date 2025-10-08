package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;

/* loaded from: classes11.dex */
public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new v();

    /* renamed from: d, reason: collision with root package name */
    public final MediaDescriptionCompat f4795d;

    /* renamed from: e, reason: collision with root package name */
    public final long f4796e;

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.f4795d = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.f4796e = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MediaSession.QueueItem {Description=" + this.f4795d + ", Id=" + this.f4796e + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        this.f4795d.writeToParcel(parcel, i16);
        parcel.writeLong(this.f4796e);
    }
}
