package ge4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.wallet.api.JsApiRequestWCPayRealnameVerifyParameter;

/* loaded from: classes8.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiRequestWCPayRealnameVerifyParameter(parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiRequestWCPayRealnameVerifyParameter[i16];
    }
}
