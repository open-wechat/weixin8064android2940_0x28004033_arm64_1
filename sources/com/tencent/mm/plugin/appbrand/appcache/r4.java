package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.NotifyWxaCommLibUpdatedEvent;

/* loaded from: classes8.dex */
public final class r4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.readInt();
        return new NotifyWxaCommLibUpdatedEvent.UpdateResult.Failed();
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NotifyWxaCommLibUpdatedEvent.UpdateResult.Failed[i16];
    }
}
