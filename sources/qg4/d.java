package qg4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.wallet_payu.security_question.model.PayUSecurityQuestion;

/* loaded from: classes10.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new PayUSecurityQuestion(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new PayUSecurityQuestion[i16];
    }
}
