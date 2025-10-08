package v8;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.source.dash.manifest.RepresentationKey;

/* loaded from: classes3.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new RepresentationKey(parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RepresentationKey[i16];
    }
}
