package ts1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.downloader_app.api.DownloadWidgetTaskInfo;

/* loaded from: classes.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new DownloadWidgetTaskInfo(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new DownloadWidgetTaskInfo[i16];
    }
}
