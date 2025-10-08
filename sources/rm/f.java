package rm;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.chatroom.storage.GroupToolItem;

/* loaded from: classes7.dex */
public class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new GroupToolItem(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GroupToolItem[i16];
    }
}
