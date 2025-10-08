package bw;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;

/* loaded from: classes7.dex */
public class e1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new IChatBotAgreement$AgreementInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IChatBotAgreement$AgreementInfo[i16];
    }
}
