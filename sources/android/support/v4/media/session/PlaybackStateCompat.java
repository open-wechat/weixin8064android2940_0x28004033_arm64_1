package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a0();

    /* renamed from: d, reason: collision with root package name */
    public final int f4807d;

    /* renamed from: e, reason: collision with root package name */
    public final long f4808e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4809f;

    /* renamed from: g, reason: collision with root package name */
    public final float f4810g;

    /* renamed from: h, reason: collision with root package name */
    public final long f4811h;

    /* renamed from: i, reason: collision with root package name */
    public final int f4812i;

    /* renamed from: m, reason: collision with root package name */
    public final CharSequence f4813m;

    /* renamed from: n, reason: collision with root package name */
    public final long f4814n;

    /* renamed from: o, reason: collision with root package name */
    public final List f4815o;

    /* renamed from: p, reason: collision with root package name */
    public final long f4816p;

    /* renamed from: q, reason: collision with root package name */
    public final Bundle f4817q;

    /* renamed from: r, reason: collision with root package name */
    public PlaybackState f4818r;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new e0();

        /* renamed from: d, reason: collision with root package name */
        public final String f4819d;

        /* renamed from: e, reason: collision with root package name */
        public final CharSequence f4820e;

        /* renamed from: f, reason: collision with root package name */
        public final int f4821f;

        /* renamed from: g, reason: collision with root package name */
        public final Bundle f4822g;

        public CustomAction(Parcel parcel) {
            this.f4819d = parcel.readString();
            this.f4820e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f4821f = parcel.readInt();
            this.f4822g = parcel.readBundle(y.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f4820e) + ", mIcon=" + this.f4821f + ", mExtras=" + this.f4822g;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f4819d);
            TextUtils.writeToParcel(this.f4820e, parcel, i16);
            parcel.writeInt(this.f4821f);
            parcel.writeBundle(this.f4822g);
        }
    }

    public PlaybackStateCompat(int i16, long j16, long j17, float f16, long j18, int i17, CharSequence charSequence, long j19, List list, long j26, Bundle bundle) {
        this.f4807d = i16;
        this.f4808e = j16;
        this.f4809f = j17;
        this.f4810g = f16;
        this.f4811h = j18;
        this.f4812i = i17;
        this.f4813m = charSequence;
        this.f4814n = j19;
        this.f4815o = new ArrayList(list);
        this.f4816p = j26;
        this.f4817q = bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f4807d + ", position=" + this.f4808e + ", buffered position=" + this.f4809f + ", speed=" + this.f4810g + ", updated=" + this.f4814n + ", actions=" + this.f4811h + ", error code=" + this.f4812i + ", error message=" + this.f4813m + ", custom actions=" + this.f4815o + ", active item id=" + this.f4816p + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f4807d);
        parcel.writeLong(this.f4808e);
        parcel.writeFloat(this.f4810g);
        parcel.writeLong(this.f4814n);
        parcel.writeLong(this.f4809f);
        parcel.writeLong(this.f4811h);
        TextUtils.writeToParcel(this.f4813m, parcel, i16);
        parcel.writeTypedList(this.f4815o);
        parcel.writeLong(this.f4816p);
        parcel.writeBundle(this.f4817q);
        parcel.writeInt(this.f4812i);
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f4807d = parcel.readInt();
        this.f4808e = parcel.readLong();
        this.f4810g = parcel.readFloat();
        this.f4814n = parcel.readLong();
        this.f4809f = parcel.readLong();
        this.f4811h = parcel.readLong();
        this.f4813m = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f4815o = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f4816p = parcel.readLong();
        this.f4817q = parcel.readBundle(y.class.getClassLoader());
        this.f4812i = parcel.readInt();
    }
}
