package com.tencent.mm.plugin.wepkg.version;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.wepkg.version.WepkgVersionUpdater$WepkgNetSceneProcessTask;

/* loaded from: classes6.dex */
public class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WepkgVersionUpdater$WepkgNetSceneProcessTask.WepkgCheckReq(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WepkgVersionUpdater$WepkgNetSceneProcessTask.WepkgCheckReq[i16];
    }
}
