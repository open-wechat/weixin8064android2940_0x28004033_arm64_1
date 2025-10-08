package com.tencent.mm.plugin.appbrand.media.record;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
public class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AudioRecordVoIPInterruptListener$StartInterruptEventListenTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AudioRecordVoIPInterruptListener$StartInterruptEventListenTask[i16];
    }
}
