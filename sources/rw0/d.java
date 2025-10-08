package rw0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.report.SubscribeMsgReporter$SubscribeMsgSettingReportInfo;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class d implements Parcelable.Creator {
    public d(i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new SubscribeMsgReporter$SubscribeMsgSettingReportInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SubscribeMsgReporter$SubscribeMsgSettingReportInfo[i16];
    }
}
