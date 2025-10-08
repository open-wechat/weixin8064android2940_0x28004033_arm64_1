package qa4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.updater.xlabupdater.config.XUpdateConfig;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b implements Parcelable.Creator {
    public b(i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new XUpdateConfig(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new XUpdateConfig[i16];
    }
}
