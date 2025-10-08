package ru0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelgeo.Addr;

/* loaded from: classes10.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        Addr addr = new Addr();
        addr.f66773d = parcel.readString();
        addr.f66774e = parcel.readString();
        addr.f66775f = parcel.readString();
        addr.f66776g = parcel.readString();
        addr.f66777h = parcel.readString();
        addr.f66778i = parcel.readString();
        addr.f66779m = parcel.readString();
        addr.f66780n = parcel.readString();
        addr.f66781o = parcel.readString();
        addr.f66782p = parcel.readString();
        addr.f66783q = parcel.readString();
        addr.f66784r = parcel.readString();
        addr.f66786t = parcel.readFloat();
        addr.f66787u = parcel.readFloat();
        addr.f66788v = parcel.readString();
        addr.f66790x = parcel.readString();
        addr.f66792z = parcel.readString();
        return addr;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new Addr[i16];
    }
}
