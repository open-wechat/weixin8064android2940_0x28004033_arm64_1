package a61;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.api.ext.HceServiceBase$CheckIsSupportHCETask;

/* loaded from: classes8.dex */
public final class j implements Parcelable.Creator {
    public j(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new HceServiceBase$CheckIsSupportHCETask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new HceServiceBase$CheckIsSupportHCETask[i16];
    }
}
