package wm4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;

/* loaded from: classes10.dex */
public final class m4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        return new XEffectConfig(in6);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new XEffectConfig[i16];
    }
}
