package om1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;

/* loaded from: classes13.dex */
public class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ShareCardInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ShareCardInfo[i16];
    }
}
