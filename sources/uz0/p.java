package uz0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.account.gatewayreg.GateWayRespData;
import com.tencent.mm.plugin.account.gatewayreg.GetMobileReqData;

/* loaded from: classes4.dex */
public final class p implements Parcelable.Creator {
    public p(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        GateWayRespData gateWayRespDataCreateFromParcel = GateWayRespData.CREATOR.createFromParcel(parcel);
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        return new GetMobileReqData(gateWayRespDataCreateFromParcel, string);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GetMobileReqData[i16];
    }
}
