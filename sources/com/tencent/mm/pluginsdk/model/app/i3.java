package com.tencent.mm.pluginsdk.model.app;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.pluginsdk.model.app.IPCInstallApp;

/* loaded from: classes6.dex */
public class i3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new IPCInstallApp.IPCInstallAppParam(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IPCInstallApp.IPCInstallAppParam[i16];
    }
}
