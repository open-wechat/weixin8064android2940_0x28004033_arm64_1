package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
public class a3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask[i16];
    }
}
