package com.tencent.mm.booter.notification.queue;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.booter.notification.NotificationItem;
import java.util.Iterator;
import java.util.LinkedList;
import pl.c;

/* loaded from: classes6.dex */
public class NotificationQueue$ParcelNotificationQueue extends LinkedList<NotificationItem> implements Parcelable {
    public static final Parcelable.Creator<NotificationQueue$ParcelNotificationQueue> CREATOR = new c();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(size());
        Iterator<NotificationItem> it = iterator();
        while (it.hasNext()) {
            parcel.writeParcelable(it.next(), 0);
        }
    }
}
