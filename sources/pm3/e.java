package pm3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.rtos.model.RtosQuickReply;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new RtosQuickReply(parcel.readInt(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RtosQuickReply[i16];
    }
}
