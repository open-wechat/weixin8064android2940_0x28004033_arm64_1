package vz1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.fav.api.DelFavoriteData;

/* loaded from: classes6.dex */
public final class b implements Parcelable.Creator {
    public b(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        DelFavoriteData delFavoriteData = new DelFavoriteData();
        delFavoriteData.f94678d = String.valueOf(parcel.readString());
        delFavoriteData.f94679e = String.valueOf(parcel.readString());
        delFavoriteData.f94680f = String.valueOf(parcel.readString());
        delFavoriteData.f94681g = String.valueOf(parcel.readString());
        delFavoriteData.f94682h = String.valueOf(parcel.readString());
        delFavoriteData.f94683i = String.valueOf(parcel.readString());
        delFavoriteData.f94684m = String.valueOf(parcel.readString());
        return delFavoriteData;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new DelFavoriteData[i16];
    }
}
