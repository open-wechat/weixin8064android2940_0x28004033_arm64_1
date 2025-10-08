package qc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.liteapp.jsapi.WxaLiteAppIPCCallbackData;

/* loaded from: classes.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WxaLiteAppIPCCallbackData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaLiteAppIPCCallbackData[i16];
    }
}
