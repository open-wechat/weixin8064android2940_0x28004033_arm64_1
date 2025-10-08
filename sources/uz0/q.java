package uz0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.account.gatewayreg.GateWayRespData;
import com.tencent.mm.plugin.account.gatewayreg.GetMobileReqData;
import com.tencent.mm.plugin.account.gatewayreg.GetMobileRespData;
import wq4.gc4;

/* loaded from: classes4.dex */
public final class q implements Parcelable.Creator {
    public q(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        GetMobileReqData.CREATOR.getClass();
        GateWayRespData gateWayRespDataCreateFromParcel = GateWayRespData.CREATOR.createFromParcel(parcel);
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        GetMobileReqData getMobileReqData = new GetMobileReqData(gateWayRespDataCreateFromParcel, string);
        gc4 gc4Var = new gc4();
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        gc4Var.fromJson(string2);
        String string3 = parcel.readString();
        return new GetMobileRespData(getMobileReqData, gc4Var, string3 != null ? string3 : "", parcel.readInt() == 1);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GetMobileRespData[i16];
    }
}
