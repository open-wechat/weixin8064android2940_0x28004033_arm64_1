package np4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.pluginsdk.nfc.NfcAID;

/* loaded from: classes7.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new NfcAID(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NfcAID[i16];
    }
}
