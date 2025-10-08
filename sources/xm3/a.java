package xm3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.scanner.api.BaseScanRequest;

/* loaded from: classes4.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new BaseScanRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BaseScanRequest[i16];
    }
}
