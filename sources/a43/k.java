package a43;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.magicbrush.texture.IPCExternalTextureEventData;

/* loaded from: classes3.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new IPCExternalTextureEventData(parcel.readInt(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IPCExternalTextureEventData[i16];
    }
}
