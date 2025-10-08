package sc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.liteapp.report.WxaLiteAppStartReport;

/* loaded from: classes12.dex */
public class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WxaLiteAppStartReport(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaLiteAppStartReport[i16];
    }
}
