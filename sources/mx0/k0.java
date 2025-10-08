package mx0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;

/* loaded from: classes7.dex */
public class k0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new OpenIMKefuStartConversationRequest(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OpenIMKefuStartConversationRequest[i16];
    }
}
