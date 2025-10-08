package j23;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;

/* loaded from: classes8.dex */
public class p0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        WxaMagicPkgInfo wxaMagicPkgInfo = new WxaMagicPkgInfo();
        wxaMagicPkgInfo.f139145d = parcel.readString();
        wxaMagicPkgInfo.f139146e = parcel.readString();
        wxaMagicPkgInfo.f139147f = parcel.readString();
        wxaMagicPkgInfo.f139148g = parcel.readString();
        wxaMagicPkgInfo.f139149h = parcel.readString();
        wxaMagicPkgInfo.f139150i = parcel.readString();
        wxaMagicPkgInfo.f139151m = parcel.readInt();
        wxaMagicPkgInfo.f139152n = parcel.readString();
        wxaMagicPkgInfo.f139153o = parcel.readString();
        wxaMagicPkgInfo.f139154p = parcel.readString();
        wxaMagicPkgInfo.f139155q = parcel.readLong();
        wxaMagicPkgInfo.f139156r = parcel.readLong();
        return wxaMagicPkgInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaMagicPkgInfo[i16];
    }
}
