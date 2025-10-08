package go;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.component.api.jumper.UICustomParam;

/* loaded from: classes.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new UICustomParam(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new UICustomParam[i16];
    }
}
