package vm4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.wxpaysdk.api.ResendMsgInfo;

/* loaded from: classes.dex */
public class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ResendMsgInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ResendMsgInfo[i16];
    }
}
