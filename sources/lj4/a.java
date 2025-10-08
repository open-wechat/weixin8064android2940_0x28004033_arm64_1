package lj4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.webview.luggage.ipc.ActiveMainProcessTask;

/* loaded from: classes6.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ActiveMainProcessTask(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ActiveMainProcessTask[i16];
    }
}
