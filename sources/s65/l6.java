package s65;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.view.ViewAnimHelper$ViewInfo;

/* loaded from: classes3.dex */
public class l6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ViewAnimHelper$ViewInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ViewAnimHelper$ViewInfo[i16];
    }
}
