package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask[i16];
    }
}
