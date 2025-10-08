package tv0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelsns.SnsAdClick;

/* loaded from: classes4.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SnsAdClick snsAdClick = new SnsAdClick();
        snsAdClick.f67320d = parcel.readInt();
        snsAdClick.f67321e = parcel.readInt();
        snsAdClick.f67322f = parcel.readLong();
        snsAdClick.f67323g = parcel.readInt();
        snsAdClick.f67324h = parcel.readInt();
        snsAdClick.f67326m = parcel.readInt();
        snsAdClick.f67327n = parcel.readInt();
        snsAdClick.f67325i = parcel.readLong();
        snsAdClick.f67329p = parcel.readLong();
        snsAdClick.f67331r = parcel.readLong();
        snsAdClick.f67332s = parcel.readLong();
        snsAdClick.f67333t = parcel.readInt();
        snsAdClick.f67334u = parcel.readString();
        return snsAdClick;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SnsAdClick[i16];
    }
}
