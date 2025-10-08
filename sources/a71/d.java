package a71;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.ui.launcher.API_openWeAppSearch$OpenSearchRequest;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        parcel.readInt();
        return new API_openWeAppSearch$OpenSearchRequest();
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new API_openWeAppSearch$OpenSearchRequest[i16];
    }
}
