package t91;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MBFramePkgManagementFsIPCInitArgs;

/* loaded from: classes8.dex */
public final class m0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new MBFramePkgManagementFsIPCInitArgs(parcel.readString(), parcel.readString(), (ICommLibReader) parcel.readParcelable(MBFramePkgManagementFsIPCInitArgs.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MBFramePkgManagementFsIPCInitArgs[i16];
    }
}
