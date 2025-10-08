package g03;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.lite.launch.WxaLiteAppLaunchInfo;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a implements Parcelable.Creator {
    public a(i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new WxaLiteAppLaunchInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaLiteAppLaunchInfo[i16];
    }
}
