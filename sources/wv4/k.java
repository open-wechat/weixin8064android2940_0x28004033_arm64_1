package wv4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.udr.api.WxUdrResource;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        o.g(source, "source");
        return new WxUdrResource(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxUdrResource[i16];
    }
}
