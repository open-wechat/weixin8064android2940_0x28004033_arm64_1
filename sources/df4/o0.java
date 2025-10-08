package df4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.wallet.wecoin.model.WecoinEncashKVData;

/* loaded from: classes6.dex */
public final class o0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new WecoinEncashKVData(source.readInt(), source.readString(), source.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WecoinEncashKVData[i16];
    }
}
