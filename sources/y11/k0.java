package y11;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.SetTextBaseLineActionArg;

/* loaded from: classes8.dex */
public class k0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SetTextBaseLineActionArg(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SetTextBaseLineActionArg[i16];
    }
}
