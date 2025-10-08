package w23;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.magicbrush.jsapi.base.RequestType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new RequestType((IPCString) parcel.readParcelable(RequestType.class.getClassLoader()), (IPCString) parcel.readParcelable(RequestType.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RequestType[i16];
    }
}
