package com.tencent.mm.plugin.webview.luggage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class b0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        LuggageMMLocalResourceProvider$GetLocalResourceInfoTask luggageMMLocalResourceProvider$GetLocalResourceInfoTask = new LuggageMMLocalResourceProvider$GetLocalResourceInfoTask(null);
        luggageMMLocalResourceProvider$GetLocalResourceInfoTask.q(parcel);
        return luggageMMLocalResourceProvider$GetLocalResourceInfoTask;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LuggageMMLocalResourceProvider$GetLocalResourceInfoTask[i16];
    }
}
