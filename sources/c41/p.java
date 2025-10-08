package c41;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.base.ReportSubmitFormTask;

/* loaded from: classes4.dex */
public class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        ReportSubmitFormTask reportSubmitFormTask = new ReportSubmitFormTask();
        reportSubmitFormTask.q(parcel);
        return reportSubmitFormTask;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ReportSubmitFormTask[i16];
    }
}
