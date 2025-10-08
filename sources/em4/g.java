package em4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.wepkg.downloader.WePkgDownloader$IWepkgUpdateCallback$RetCode;

/* loaded from: classes6.dex */
public class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return WePkgDownloader$IWepkgUpdateCallback$RetCode.values()[parcel.readInt()];
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WePkgDownloader$IWepkgUpdateCallback$RetCode[i16];
    }
}
