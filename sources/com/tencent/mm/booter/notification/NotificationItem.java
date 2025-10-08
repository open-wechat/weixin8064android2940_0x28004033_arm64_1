package com.tencent.mm.booter.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.R;
import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Set;
import s3.g1;
import s3.j1;
import s3.l1;

/* loaded from: classes9.dex */
public class NotificationItem implements Parcelable {
    public static final Parcelable.Creator<NotificationItem> CREATOR = new j0();

    /* renamed from: d */
    public int f60551d;

    /* renamed from: e */
    public Bitmap f60552e;

    /* renamed from: f */
    public Notification f60553f;

    /* renamed from: g */
    public PendingIntent f60554g;

    /* renamed from: h */
    public String f60555h;

    /* renamed from: i */
    public long f60556i;

    /* renamed from: m */
    public int f60557m;

    /* renamed from: n */
    public boolean f60558n;

    /* renamed from: o */
    public final int f60559o;

    /* renamed from: p */
    public int f60560p;

    public NotificationItem(int i16, String str, Notification notification) {
        this(i16, str, notification, true, 0);
    }

    public final void a(Context context) {
        if (context == null) {
            return;
        }
        Notification notification = this.f60553f;
        if (notification == null) {
            m2.e("MicroMsg.NotificationItem", "error, notify but mNotification == null", null);
            return;
        }
        Context context2 = a3.f181960a;
        if (context2 == null) {
            m2.e("MicroMsg.NotificationItem", "error, safeCheck but MMApplicationContext.getContext() == null", null);
        } else {
            if (context2.getResources().getDrawable(notification.icon) == null) {
                this.f60553f.icon = R.drawable.icon;
            }
        }
        Integer numValueOf = Integer.valueOf(this.f60553f.defaults);
        Notification notification2 = this.f60553f;
        m2.j("MicroMsg.NotificationItem", "notificaiton.defaults: %d, notification.sound: %s, notification.vibrate: %s", numValueOf, notification2.sound, ql.z.a(notification2.vibrate));
        try {
            Set set = ql.e.f337860b;
            boolean z16 = true;
            if (((AudioManager) a3.f181960a.getSystemService("audio")).getRingerMode() == 1) {
                Notification notification3 = this.f60553f;
                if (notification3.defaults != 2 && notification3.vibrate == null) {
                    notification3.defaults = 0;
                    notification3.sound = null;
                    m2.j("MicroMsg.NotificationItem", "mode == vibrate & wechat shake is close, so notification switch to silent", null);
                }
            }
            if (eo.h.c(26)) {
                m2.j("MicroMsg.NotificationItem", "manual add led to notification", null);
                Notification notification4 = this.f60553f;
                notification4.ledARGB = -16711936;
                notification4.ledOnMS = 300;
                notification4.ledOffMS = 1000;
            }
            Context context3 = a3.f181960a;
            l1 l1Var = new l1(context3);
            int i16 = this.f60551d;
            Notification notification5 = this.f60553f;
            Bundle bundle = notification5.extras;
            if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
                z16 = false;
            }
            NotificationManager notificationManager = l1Var.f351633b;
            if (z16) {
                g1 g1Var = new g1(context3.getPackageName(), i16, null, notification5);
                synchronized (l1.f351630f) {
                    if (l1.f351631g == null) {
                        l1.f351631g = new j1(context3.getApplicationContext());
                    }
                    l1.f351631g.f351618e.obtainMessage(0, g1Var).sendToTarget();
                }
                notificationManager.cancel(null, i16);
            } else {
                notificationManager.notify(null, i16, notification5);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.NotificationItem", e16, "Notification Exception?", new Object[0]);
        }
        long j16 = this.f60556i;
        if (j16 == 0 || j16 == 0) {
            return;
        }
        String string = ((r4) u2.j()).getString("com.tencent.preference.notification.key.all.notified.msgid", "");
        if (string.length() > 3000) {
            string = string.substring(string.length() / 2, string.length());
        }
        if (e0.f(j16)) {
            return;
        }
        String str = string + j16 + "%";
        r4 r4Var = (r4) u2.j();
        r4Var.getClass();
        r4Var.putString("com.tencent.preference.notification.key.all.notified.msgid", str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "id: " + this.f60551d + ",msgId: " + this.f60556i + ",userName: " + this.f60555h + ",unreadCount: " + this.f60557m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f60551d);
        String str = this.f60555h;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        parcel.writeParcelable(this.f60552e, 0);
        parcel.writeParcelable(this.f60553f, 0);
        parcel.writeParcelable(this.f60554g, 0);
        parcel.writeByte(this.f60558n ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f60556i);
        parcel.writeInt(this.f60557m);
    }

    public NotificationItem(int i16, Notification notification, boolean z16) {
        this(i16, null, notification, z16, 0);
    }

    public NotificationItem(int i16, String str, Notification notification, boolean z16, int i17) {
        this.f60556i = 0L;
        this.f60557m = 0;
        this.f60558n = true;
        this.f60559o = 0;
        this.f60560p = 0;
        this.f60551d = i16;
        this.f60555h = str;
        this.f60552e = notification.largeIcon;
        this.f60553f = notification;
        this.f60558n = z16;
        this.f60559o = i17;
    }

    public NotificationItem(Parcel parcel, j0 j0Var) {
        this.f60551d = -1;
        this.f60556i = 0L;
        this.f60557m = 0;
        this.f60558n = true;
        this.f60559o = 0;
        this.f60560p = 0;
        if (parcel == null) {
            return;
        }
        this.f60551d = parcel.readInt();
        this.f60555h = parcel.readString();
        this.f60552e = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.f60553f = (Notification) parcel.readParcelable(Notification.class.getClassLoader());
        this.f60554g = (PendingIntent) parcel.readParcelable(PendingIntent.class.getClassLoader());
        this.f60558n = parcel.readByte() != 0;
        this.f60556i = parcel.readLong();
        this.f60557m = parcel.readInt();
    }
}
