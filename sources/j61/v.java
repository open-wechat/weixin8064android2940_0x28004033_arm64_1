package j61;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.page.JsApiNavigateToWC$LaunchArgs;

/* loaded from: classes6.dex */
public final class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiNavigateToWC$LaunchArgs(parcel.readString(), parcel.readBundle(JsApiNavigateToWC$LaunchArgs.class.getClassLoader()), (AppBrandInitConfigWC) parcel.readParcelable(JsApiNavigateToWC$LaunchArgs.class.getClassLoader()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiNavigateToWC$LaunchArgs[i16];
    }
}
