package co4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo;

/* loaded from: classes11.dex */
public class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ILightPushService$VoipInviteInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ILightPushService$VoipInviteInfo[i16];
    }
}
