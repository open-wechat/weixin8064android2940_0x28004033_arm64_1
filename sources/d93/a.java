package d93;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.eg4;

/* loaded from: classes6.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.field_id = parcel.readString();
        multiTaskInfo.field_type = parcel.readInt();
        multiTaskInfo.field_createTime = parcel.readLong();
        multiTaskInfo.field_updateTime = parcel.readLong();
        eg4 eg4Var = new eg4();
        eg4Var.set(0, parcel.readString());
        eg4Var.set(1, parcel.readString());
        eg4Var.set(2, parcel.readString());
        eg4Var.set(3, Integer.valueOf(parcel.readInt()));
        eg4Var.set(4, parcel.readString());
        eg4Var.set(5, parcel.readString());
        eg4Var.set(6, Integer.valueOf(parcel.readInt()));
        eg4Var.set(7, Boolean.valueOf(parcel.readInt() != 0));
        multiTaskInfo.field_showData = eg4Var;
        try {
            byte[] bArr = new byte[parcel.readInt()];
            parcel.readByteArray(bArr);
            multiTaskInfo.field_data = bArr;
        } catch (Exception e16) {
            m2.e("MicroMsg.MultiTaskInfo", "read ext info error: %s", e16.getMessage());
        }
        return multiTaskInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MultiTaskInfo[i16];
    }
}
