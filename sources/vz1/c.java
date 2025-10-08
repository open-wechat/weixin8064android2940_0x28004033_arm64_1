package vz1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.fav.api.DoFavoriteData;

/* loaded from: classes6.dex */
public final class c implements Parcelable.Creator {
    public c(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        DoFavoriteData doFavoriteData = new DoFavoriteData();
        doFavoriteData.f94685d = String.valueOf(parcel.readString());
        doFavoriteData.f94686e = String.valueOf(parcel.readString());
        doFavoriteData.f94687f = String.valueOf(parcel.readString());
        doFavoriteData.f94688g = String.valueOf(parcel.readString());
        doFavoriteData.f94689h = String.valueOf(parcel.readString());
        doFavoriteData.f94690i = String.valueOf(parcel.readString());
        doFavoriteData.f94691m = String.valueOf(parcel.readString());
        doFavoriteData.f94692n = String.valueOf(parcel.readString());
        doFavoriteData.f94693o = String.valueOf(parcel.readString());
        return doFavoriteData;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new DoFavoriteData[i16];
    }
}
