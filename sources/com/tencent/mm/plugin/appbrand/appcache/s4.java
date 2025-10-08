package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.NotifyWxaCommLibUpdatedEvent;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class s4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new NotifyWxaCommLibUpdatedEvent.UpdateResult.Succeed((ICommLibReader) parcel.readParcelable(NotifyWxaCommLibUpdatedEvent.UpdateResult.Succeed.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NotifyWxaCommLibUpdatedEvent.UpdateResult.Succeed[i16];
    }
}
