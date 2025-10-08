package l23;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.magicbrush.base.MBJsEventBase;

/* loaded from: classes8.dex */
public final class e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new MBJsEventBase(parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MBJsEventBase[i16];
    }
}
