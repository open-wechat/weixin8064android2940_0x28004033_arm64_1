package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiLuggageCheckIsSupportSoterAuthentication$GetIsSupportSoterTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiLuggageCheckIsSupportSoterAuthentication$GetIsSupportSoterTask[i16];
    }
}
