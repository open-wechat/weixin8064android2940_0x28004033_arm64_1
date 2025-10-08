package com.tencent.mm.booter.notification;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import s3.l1;

/* loaded from: classes9.dex */
public abstract class a {
    public int a(NotificationItem notificationItem, ql.z zVar) {
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i16 = -1;
        if (notificationItem == null) {
            return -1;
        }
        synchronized (notificationItem) {
            int iH = notificationItem.f60551d;
            if (iH == -1) {
                iH = pl.f.f328105a.h(notificationItem.f60555h, notificationItem.f60558n);
            }
            notificationItem.f60551d = iH;
            Context context = a3.f181960a;
            NotificationItem notificationItem2 = null;
            if (context == null) {
                m2.e("MicroMsg.NotificationItem", "error, show notification but MMApplicationContext.getContext() == null", null);
            } else if (notificationItem.f60553f == null) {
                m2.e("MicroMsg.NotificationItem", "error, show notification but mNotification == null", null);
            } else {
                pl.g gVar = pl.f.f328105a;
                String str2 = notificationItem.f60555h;
                gVar.getClass();
                if (!x8.K0(str2)) {
                    Iterator it = gVar.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        NotificationItem notificationItem3 = (NotificationItem) it.next();
                        if (notificationItem3 != null && (str = notificationItem3.f60555h) != null && str.equals(str2)) {
                            notificationItem2 = notificationItem3;
                            break;
                        }
                    }
                }
                if (notificationItem2 != null) {
                    pl.f.f328105a.f328106d = notificationItem2.f60551d;
                }
                if (notificationItem2 != null && (charSequence = notificationItem2.f60553f.tickerText) != null && (charSequence2 = notificationItem.f60553f.tickerText) != null && charSequence.equals(charSequence2)) {
                    notificationItem.f60553f.tickerText = ((Object) notificationItem.f60553f.tickerText) + " ";
                }
                pl.g gVar2 = pl.f.f328105a;
                NotificationItem notificationItemJ = gVar2.j(notificationItem);
                if (notificationItemJ != null) {
                    gVar2.d(new l1(a3.f181960a), notificationItemJ.f60551d);
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    Notification notification = notificationItem.f60553f;
                    int iC = zVar == null ? 0 : zVar.c() - gVar2.e();
                    notification.number = iC;
                    notificationItem.f60560p = iC;
                } else {
                    notificationItem.f60560p = h0.a(notificationItem.f60553f, zVar);
                }
                nl.w.e("launcher");
                notificationItem.a(context);
                i16 = notificationItem.f60551d;
            }
        }
        return i16;
    }
}
