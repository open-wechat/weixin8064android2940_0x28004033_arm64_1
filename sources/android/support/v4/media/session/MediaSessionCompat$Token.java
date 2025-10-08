package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new x();

    /* renamed from: d, reason: collision with root package name */
    public final Object f4798d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final Object f4799e;

    /* renamed from: f, reason: collision with root package name */
    public f f4800f;

    /* renamed from: g, reason: collision with root package name */
    public p5.e f4801g;

    public MediaSessionCompat$Token(Object obj, f fVar, p5.e eVar) {
        this.f4799e = obj;
        this.f4800f = fVar;
        this.f4801g = eVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSessionCompat$Token)) {
            return false;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) obj;
        Object obj2 = this.f4799e;
        if (obj2 == null) {
            return mediaSessionCompat$Token.f4799e == null;
        }
        Object obj3 = mediaSessionCompat$Token.f4799e;
        if (obj3 == null) {
            return false;
        }
        return obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.f4799e;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable((Parcelable) this.f4799e, i16);
    }
}
