package xn;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.compatible.loader.PluginDescription;

/* loaded from: classes.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new PluginDescription(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new PluginDescription[i16];
    }
}
