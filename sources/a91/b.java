package a91;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.language.AppBrandOnLanguageChangeIPCMessage;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new AppBrandOnLanguageChangeIPCMessage(parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandOnLanguageChangeIPCMessage[i16];
    }
}
