package sf2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.finder.model.MediaSelectedData;

/* loaded from: classes.dex */
public class i5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MediaSelectedData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MediaSelectedData[i16];
    }
}
