package xm3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;

/* loaded from: classes4.dex */
public class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ScanGoodsRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ScanGoodsRequest[i16];
    }
}
